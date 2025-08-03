$(document).ready(function () {
    let selectedJobId = null;

    // Load all jobs on page load
    fetchJobs();

    // Fetch all jobs
    function fetchJobs() {
        $.ajax({
            url: 'http://localhost:8080/api/v1/job/alljobs',
            method: 'PUT',
            success: function (data) {
                renderJobs(data);
            },
            error: function () {
                alert("Failed to load job data.");
            }
        });
    }

    // Render jobs to table
    function renderJobs(jobs) {
        const tbody = $('#jobsTableBody');
        tbody.empty();

        jobs.forEach((job, index) => {
            tbody.append(`
                <tr>
                    <td>${index + 1}</td>
                    <td>${job.jobTitle}</td>
                    <td>${job.company}</td>
                    <td>${job.location}</td>
                    <td>${job.type}</td>
                    <td>${job.description || '-'}</td>
                    <td><span class="badge bg-${job.active ? 'success' : 'secondary'}">${job.active ? 'Active' : 'Inactive'}</span></td>
                    <td>
                        <button class="btn btn-sm btn-warning me-2 edit-btn" data-id="${job.jobId}">Edit</button>
                        <button class="btn btn-sm btn-danger delete-btn" data-id="${job.jobId}">Toggle Status</button>
                    </td>
                </tr>
            `);
        });
    }

    // Create job
    $('#saveJobBtn').click(function () {
        const job = {
            jobTitle: $('#jobTitle').val(),
            company: $('#companyName').val(),
            location: $('#jobLocation').val(),
            type: $('#jobType').val(),
            description: $('#jobDescription').val()
        };

        $.ajax({
            url: 'http://localhost:8080/api/v1/job/create',
            method: 'POST',
            contentType: 'application/json',
            data: JSON.stringify(job),
            success: function () {
                fetchJobs();
                $('#addJobForm')[0].reset();
            },
            error: function () {
                alert("Failed to create job.");
            }
        });
    });

    // Populate edit form
    $(document).on('click', '.edit-btn', function () {
        selectedJobId = $(this).data('id');

        $.ajax({
            url: 'http://localhost:8080/api/v1/job/alljobs',
            method: 'PUT',
            success: function (data) {
                const job = data.find(j => j.jobId === selectedJobId);
                if (job) {
                    $('#editJobId').val(job.jobId);
                    $('#editJobTitle').val(job.jobTitle);
                    $('#editCompanyName').val(job.company);
                    $('#editJobLocation').val(job.location);
                    $('#editJobType').val(job.type);
                    $('#editJobDescription').val(job.description);
                    $('#editJobModal').modal('show');
                }
            }
        });
    });

    // Update job
    $('#updateJobBtn').click(function () {
        const updatedJob = {
            jobId: $('#editJobId').val(),
            jobTitle: $('#editJobTitle').val(),
            company: $('#editCompanyName').val(),
            location: $('#editJobLocation').val(),
            type: $('#editJobType').val(),
            description: $('#editJobDescription').val()
        };

        $.ajax({
            url: 'http://localhost:8080/api/v1/job/edit',
            method: 'PUT',
            contentType: 'application/json',
            data: JSON.stringify(updatedJob),
            success: function () {
                fetchJobs();
            },
            error: function () {
                alert("Failed to update job.");
            }
        });
    });

    // Toggle job status
    $(document).on('click', '.delete-btn', function () {
        const id = $(this).data('id');
        $.ajax({
            url: `http://localhost:8080/api/v1/job/status/${id}`,
            method: 'PATCH',
            success: function () {
                fetchJobs();
            },
            error: function () {
                alert("Failed to change status.");
            }
        });
    });

    // Search jobs
    $('#searchInput').on('input', function () {
        const keyword = $(this).val().trim();
        if (keyword === '') {
            fetchJobs();
        } else {
            $.ajax({
                url: `http://localhost:8080/api/v1/job/search/${keyword}`,
                method: 'GET',
                success: function (data) {
                    renderJobs(data);
                },
                error: function () {
                    alert("Search failed.");
                }
            });
        }
    });
    $(document).ready(function () {
        let jobsData = [];
        const jobsPerPage = 5;
        let currentPage = 1;


        reloadJobs();


        function fetchJobs(callback) {
            $.ajax({
                url: 'http://localhost:8080/api/v1/job/alljobs',
                method: 'PUT',
                success: function (data) {
                    jobsData = data;
                    if (callback) callback();
                },
                error: function () {
                    alert("Failed to load job data.");
                }
            });
        }

        // Reload and reset to page 1
        function reloadJobs() {
            currentPage = 1; // ✅
            fetchJobs(function () {
                renderPagination(jobsData);
                renderJobs(jobsData, currentPage);
            });
        }

        // Render jobs on current page
        function renderJobs(jobs, page) {
            const tbody = $('#jobsTableBody');
            tbody.empty();

            const start = (page - 1) * jobsPerPage;
            const end = start + jobsPerPage;
            const paginatedJobs = jobs.slice(start, end);

            paginatedJobs.forEach((job, index) => {
                tbody.append(`
                <tr>
                    <td>${start + index + 1}</td>
                    <td>${job.jobTitle}</td>
                    <td>${job.company}</td>
                    <td>${job.location}</td>
                    <td>${job.type}</td>
                    <td>${job.description || '-'}</td>
                    <td><span class="badge bg-${job.active ? 'success' : 'secondary'}">${job.active ? 'Active' : 'Inactive'}</span></td>
                    <td>
                        <button class="btn btn-sm btn-warning me-2 edit-btn" data-id="${job.jobId}">Edit</button>
                        <button class="btn btn-sm btn-danger delete-btn" data-id="${job.jobId}">Toggle Status</button>
                    </td>
                </tr>
            `);
            });
        }

        // Render pagination buttons
        function renderPagination(jobs) {
            const totalPages = Math.ceil(jobs.length / jobsPerPage);
            const pagination = $('#pagination');
            pagination.empty();

            for (let i = 1; i <= totalPages; i++) {
                pagination.append(`
                <li class="page-item ${i === currentPage ? 'active' : ''}">
                    <button class="page-link page-btn" data-page="${i}">${i}</button>
                </li>
            `);
            }
        }

        // Handle page button click
        $(document).on('click', '.page-btn', function () {
            currentPage = parseInt($(this).data('page'));
            renderJobs(jobsData, currentPage);
            renderPagination(jobsData);
        });

        // Handle search input
        $('#searchInput').on('input', function () {
            const keyword = $(this).val().trim();
            if (keyword === '') {
                reloadJobs();
            } else {
                currentPage = 1; // Reset to first page on search
                $.ajax({
                    url: `http://localhost:8080/api/v1/job/search/${keyword}`,
                    method: 'GET',
                    success: function (data) {
                        jobsData = data;
                        renderPagination(jobsData);
                        renderJobs(jobsData, currentPage);
                    },
                    error: function () {
                        alert("Search failed.");
                    }
                });
            }
        });

        // ✅ Example place to use reloadJobs() after saving/updating/toggling job
        // Example:
        // success: function () {
        //     reloadJobs();
        //     $('#addJobForm')[0].reset();
        // }

    });

});

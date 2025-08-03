package org.example.back_end.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.back_end.dto.JobDTO;
import org.example.back_end.entity.Job;
import org.example.back_end.exception.ResourceNotFoundException;
import org.example.back_end.exception.ResponseStatusException;
import org.example.back_end.exception.jobCreationException;
import org.example.back_end.repository.JobRepository;
import org.example.back_end.service.JobService;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.client.ResourceAccessException;

import java.util.List;

@Service
@RequiredArgsConstructor

public class JobServiceImpl  implements JobService {

    private final JobRepository jobRepository;
    private final ModelMapper modelMapper;

    @Override
    public void saveJob(JobDTO jobDTO) {
        jobRepository.save(modelMapper.map(jobDTO, Job.class));
        if (jobDTO.getId() != null) {
            throw new jobCreationException("Job id not saved successfully");
        }
    }

    @Override
    public void updateJob(JobDTO jobDTO) {
        jobRepository.save(modelMapper.map(jobDTO, Job.class));
        if (jobDTO.getId() != null) {
            throw new ResponseStatusException("Job id not updated");
        }
    }

    @Override
    public List<JobDTO> getAllJobs(){
        List<Job> allJobs = jobRepository.findAll();
        if(allJobs.isEmpty()){
            throw new ResourceNotFoundException("No Jobs found");
        }
        return modelMapper.map(allJobs,new TypeToken<List<JobDTO>>(){}.getType());

    }

    @Override
    public void changeJobStatus(String id) {
        jobRepository.updateJobStatus(id);

    }

    @Override
    public List<JobDTO> getAllJobsByKeyword(String keyword) {
        List<Job>list=jobRepository.findByJobTitleContainingIgnoreCase(keyword);
        return modelMapper.map(list,new TypeToken<List<JobDTO>>(){}.getType());
    }





}

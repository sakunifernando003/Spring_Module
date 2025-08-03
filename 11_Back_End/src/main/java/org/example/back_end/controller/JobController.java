package org.example.back_end.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.back_end.dto.JobDTO;
import org.example.back_end.service.JobService;
import org.example.back_end.util.APIResponse;
import org.springframework.boot.autoconfigure.batch.BatchProperties;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("api/v1/job")
@RestController
@RequiredArgsConstructor
@CrossOrigin
@Slf4j

public class JobController {

    //constructor injection
    private final JobService jobService;

    //bean validation
    @PostMapping("create")
    public ResponseEntity<APIResponse> createJob(@Valid @RequestBody JobDTO jobDTO) {
        log.info("INFO- Job created");
        log.warn("WARN- Job created");
        log.trace("TRACE-Job created");
        log.debug("DEBUG - Job created");
        log.error("ERROR - Job created");

        jobService.saveJob(jobDTO);

      return  ResponseEntity.ok(new APIResponse(200,"success",null));


    }

    @PutMapping("edit")
    public ResponseEntity<APIResponse> updateJob(@RequestBody JobDTO jobDTO) {
        jobService.updateJob(jobDTO);
        return  ResponseEntity.ok(new APIResponse(200,"success",null));
    }

    @PutMapping("alljobs")
    public ResponseEntity<APIResponse> getAllJobs() {

        List<JobDTO> jobDTOS = jobService.getAllJobs();
        return ResponseEntity.ok(
                new APIResponse(
                        200,
                        "success",
                        jobDTOS
                )

        );

    }

    @PatchMapping("status/{id}")
    public ResponseEntity<APIResponse> changeStatus(@PathVariable String id) {
        jobService.changeJobStatus(id);
        return  ResponseEntity.ok(new APIResponse(200,"job status changed successfully",null));

    }

    @GetMapping("search/{keyword}")
    public ResponseEntity<APIResponse> searchJobs(@PathVariable("keyword") String keyword) {

        List<JobDTO>jobDTOS=jobService.getAllJobsByKeyword(keyword);
        return  ResponseEntity.ok(new APIResponse(200,"job search changed successfully",jobDTOS));

    }
}

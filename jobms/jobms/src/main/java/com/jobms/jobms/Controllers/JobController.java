package com.jobms.jobms.Controllers;

import com.jobms.jobms.Interfaces.JobService;
import com.jobms.jobms.ResponseObject.Job;
import com.jobms.jobms.ResponseObject.JobAndCompanyDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/job")
public class JobController {

    private JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @GetMapping
    public ResponseEntity<List<JobAndCompanyDTO>> getAllJobs(){
        return ResponseEntity.ok(jobService.getAllJob());
    }

    @PostMapping
    public ResponseEntity<String> addJob(@RequestBody Job job){
        return ResponseEntity.ok(jobService.addJob(job));
    }

    @DeleteMapping
    public ResponseEntity<String> deleteAll(){
        return ResponseEntity.ok(jobService.deleteAllJob());
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobAndCompanyDTO> getById(@PathVariable Long id){
       return jobService.getJobById(id)
               .map(ResponseEntity::ok)
               .orElseGet(()->ResponseEntity.noContent().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteById(@PathVariable Long id){
        return ResponseEntity.ok(jobService.deleteJobById(id));
    }


    @PutMapping("/{jobid}")
    public ResponseEntity<String> updateJob(@PathVariable Long jobid,@RequestBody Job updatedJob){
        return ResponseEntity.ok(jobService.updateJob(jobid,updatedJob));
    }

}

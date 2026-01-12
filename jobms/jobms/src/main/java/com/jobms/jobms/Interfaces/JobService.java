package com.jobms.jobms.Interfaces;

import com.jobms.jobms.ResponseObject.Job;
import com.jobms.jobms.ResponseObject.JobAndCompanyDTO;

import java.util.List;
import java.util.Optional;

public interface JobService {

    List<JobAndCompanyDTO> getAllJob();

    String addJob(Job job);

    String deleteAllJob();

    Optional<JobAndCompanyDTO> getJobById(Long id);

    String deleteJobById(Long id);

    String updateJob(Long id, Job updatedJob);


}

package com.jobms.jobms.Impl;


import com.jobms.jobms.Interfaces.CompanyFeign;
import com.jobms.jobms.Interfaces.JobRepository;
import com.jobms.jobms.Interfaces.JobService;
import com.jobms.jobms.Interfaces.ReviewFeign;
import com.jobms.jobms.ResponseObject.Company;
import com.jobms.jobms.ResponseObject.Job;
import com.jobms.jobms.ResponseObject.JobAndCompanyDTO;
import com.jobms.jobms.ResponseObject.Review;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class JobServiceImpl implements JobService {

//    @Autowired
//    private RestTemplate restTemplate;
//
    private CompanyFeign companyFeignClient;
    private ReviewFeign  reviewFeignClient;
    private JobRepository jobRepository;

    public JobServiceImpl(JobRepository jobRepository, ReviewFeign reviewFeignClient, CompanyFeign companyFeignClient) {
        this.jobRepository = jobRepository;
        this.reviewFeignClient = reviewFeignClient;
        this.companyFeignClient = companyFeignClient;
    }

    @Override
    public List<JobAndCompanyDTO> getAllJob() {

        List<Job> jobs =jobRepository.findAll();

        return getAllJobAndCompnayDTO(jobs);
    }

    @Override
    public String addJob(Job job) {
        jobRepository.save(job);
        return "Job added successfully";
    }

    @Override
    public String deleteAllJob() {
        jobRepository.deleteAll();
        return "All Job are removed";
    }

    @Override
    public Optional<JobAndCompanyDTO> getJobById(Long jobid) {
        Job job = jobRepository.findById(jobid).orElse(null);
        JobAndCompanyDTO jobAndCompanyDTO = new JobAndCompanyDTO();

        if (job != null) {
//            jobAndCompanyDTO.setCompany(restTemplate.getForObject("http://COMPANYMS/company/"+job.getCompanyId(), Company.class));
            jobAndCompanyDTO.setJobName(job.getJobName());
            jobAndCompanyDTO.setId(jobid);
            jobAndCompanyDTO.setDiscription(job.getDiscription());
            jobAndCompanyDTO.setCompanyName(job.getCompanyName());
            jobAndCompanyDTO.setLocation(job.getLocation());
            jobAndCompanyDTO.setMaxSalary(job.getMaxSalary());
            jobAndCompanyDTO.setMinSalary(job.getMinSalary());
//            jobAndCompanyDTO.setReviews(restTemplate.exchange("http://REVIEWMS/review?companyId=" + job.getCompanyId(), HttpMethod.GET, null, new ParameterizedTypeReference<List<Review>>(){}).getBody());
            jobAndCompanyDTO.setCompany(companyFeignClient.getCompany(job.getCompanyId()));
        }   jobAndCompanyDTO.setReviews(reviewFeignClient.getAllReviewByCompany(job.getCompanyId()));
        return Optional.of(jobAndCompanyDTO);
    }

    @Override
    public String deleteJobById(Long jobid) {
        jobRepository.deleteById(jobid);
        return "Job deleted successfully";
    }

    @Override
    public String updateJob(Long jobid,Job updatedJob) {
       Job job= jobRepository.findById(jobid).orElse(null);
       if(job!=null){
           job.setJobName(updatedJob.getJobName());
           job.setCompanyId(updatedJob.getCompanyId());
           job.setCompanyName(updatedJob.getCompanyName());
           job.setDiscription(updatedJob.getDiscription());
           job.setLocation(updatedJob.getLocation());
           job.setMaxSalary(updatedJob.getMaxSalary());
           job.setMinSalary(updatedJob.getMinSalary());
           jobRepository.save(job);
       }
        return "Job updated successfully";
    }

    public List<JobAndCompanyDTO> getAllJobAndCompnayDTO(List<Job> jobs){

        List<JobAndCompanyDTO> jobAndCompanyDTOS = new ArrayList<>();
        for(Job job : jobs ){
         JobAndCompanyDTO jobAndCompanyDTO = new JobAndCompanyDTO();
         jobAndCompanyDTO.setJobName(job.getJobName());
         jobAndCompanyDTO.setDiscription(job.getDiscription());
         jobAndCompanyDTO.setCompanyName(job.getCompanyName());
         jobAndCompanyDTO.setMaxSalary(job.getMaxSalary());
         jobAndCompanyDTO.setMinSalary(job.getMinSalary());
         jobAndCompanyDTO.setId(job.getId());
         jobAndCompanyDTO.setLocation(job.getLocation());
//         jobAndCompanyDTO.setCompany(restTemplate.getForObject("http://COMPANYMS/company/"+job.getCompanyId(), Company.class));
//         jobAndCompanyDTO.setReviews(restTemplate.exchange("http://REVIEWMS/review?companyId=" + job.getCompanyId(), HttpMethod.GET, null, new ParameterizedTypeReference<List<Review>>(){}).getBody());
            jobAndCompanyDTO.setCompany(companyFeignClient.getCompany(job.getCompanyId()));
            jobAndCompanyDTO.setReviews(reviewFeignClient.getAllReviewByCompany(job.getCompanyId()));
            jobAndCompanyDTOS.add(jobAndCompanyDTO);
        }
        return jobAndCompanyDTOS ;
    }

}

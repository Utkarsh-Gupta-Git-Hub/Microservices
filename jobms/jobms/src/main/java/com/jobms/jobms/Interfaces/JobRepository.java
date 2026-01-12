package com.jobms.jobms.Interfaces;

import com.jobms.jobms.ResponseObject.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface JobRepository extends JpaRepository<Job,Long> {

    List<Job> findAll();

    Job save(Job job);

    void deleteAll();

    Optional<Job> findById(Long jobid);

    void deleteById(Long jobid);


}

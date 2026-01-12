package com.jobms.jobms.Interfaces;

import com.jobms.jobms.ResponseObject.Company;
import com.jobms.jobms.ResponseObject.Review;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name="REVIEWMS")
public interface ReviewFeign {

    @GetMapping("/review")
    List<Review> getAllReviewByCompany(@RequestParam("companyId") Long companyid);

}

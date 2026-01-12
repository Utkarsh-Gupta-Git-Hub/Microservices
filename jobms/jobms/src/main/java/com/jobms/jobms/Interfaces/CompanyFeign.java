package com.jobms.jobms.Interfaces;

import com.jobms.jobms.ResponseObject.Company;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="COMPANYMS")
public interface CompanyFeign {

    @GetMapping("/company/{id}")
    Company getCompany(@PathVariable Long id);

}

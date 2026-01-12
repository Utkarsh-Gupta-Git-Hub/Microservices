package com.companyms.companyms.companys;


import java.util.List;
import java.util.Optional;

public interface CompanyService {

    List<Company> getAllCompany();

    String addCompany(Company company);

    String deleteAllCompany();

    Optional<Company> getCompanyById(Long id);

    String deleteCompanyById(Long id);

    String updateCompany(Long id,Company updatedCompany);
}

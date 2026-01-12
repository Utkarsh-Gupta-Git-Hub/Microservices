package com.companyms.companyms.companys;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CompanyServiceImpl implements CompanyService {


    private CompanyRepository companyRepository;

    public CompanyServiceImpl(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    @Override
    public List<Company> getAllCompany() {
        return companyRepository.findAll();
    }

    @Override
    public String addCompany(Company company) {
        companyRepository.save(company);
        return "company added successfully";
    }

    @Override
    public String deleteAllCompany() {
        companyRepository.deleteAll();
        return "All company are removed";
    }

    @Override
    public Optional<Company> getCompanyById(Long id) {
        return companyRepository.findById(id);
    }

    @Override
    public String deleteCompanyById(Long id) {
        companyRepository.deleteById(id);
        return "company deleted successfully";
    }

    @Override
    public String updateCompany(Long id,Company updatedCompany) {
      Company company = getCompanyById(id).orElse(null);
      if(company!=null){
          updatedCompany.setComapnyId(company.getComapnyId());
      }
       companyRepository.save(updatedCompany);
        return "company updated successfully";
    }
}

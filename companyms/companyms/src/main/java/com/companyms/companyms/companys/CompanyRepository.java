package com.companyms.companyms.companys;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CompanyRepository extends JpaRepository<Company,Long> {

    List<Company> findAll();

     Company save(Company company);

    void deleteAll();

    Optional<Company> findById(Long comapnyid);

    void deleteById(Long companyid);

}

package com.companyms.companyms.companys;



import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/company")
public class CompanyController {

    private CompanyService companyService;

    public CompanyController(CompanyService companyService) {
        this.companyService = companyService;
    }

    @GetMapping
    public ResponseEntity<List<Company>> getAllCompanys(){
        return ResponseEntity.ok(companyService.getAllCompany());
    }

    @PostMapping
    public ResponseEntity<String> addCompany(@RequestBody Company company){
        return ResponseEntity.ok(companyService.addCompany(company));
    }

    @DeleteMapping
    public ResponseEntity<String> deleteAll(){
        return ResponseEntity.ok(companyService.deleteAllCompany());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Company> getById(@PathVariable Long id){
       return companyService.getCompanyById(id)
               .map(ResponseEntity::ok)
               .orElseGet(()->ResponseEntity.noContent().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteById(@PathVariable Long id){
        return ResponseEntity.ok(companyService.deleteCompanyById(id));
    }


    @PutMapping("/{id}")
    public ResponseEntity<String> updateCompany(@PathVariable Long id,@RequestBody Company updatedCompany){
        return ResponseEntity.ok(companyService.updateCompany(id,updatedCompany));
    }

}

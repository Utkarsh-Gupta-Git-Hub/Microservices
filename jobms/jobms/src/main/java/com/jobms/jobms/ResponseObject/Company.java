
    package com.jobms.jobms.ResponseObject;



import jakarta.persistence.*;

    @Entity
    public class Company {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        private String companyName;
        private String location;
        private String description;


        public Long getComapnyId() {
            return id;
        }

        public void setComapnyId(Long comapnyId) {
            this.id = comapnyId;
        }

        public String getCompanyName() {
            return companyName;
        }

        public void setCompanyName(String companyName) {
            this.companyName = companyName;
        }

        public String getLocation() {
            return location;
        }

        public void setLocation(String location) {
            this.location = location;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }
    }



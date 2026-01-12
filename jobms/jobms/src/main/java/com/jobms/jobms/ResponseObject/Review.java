package com.jobms.jobms.ResponseObject;



public class Review {
    private int rating;
    private String discription;

    public Long getCompanyId() {
        return companyId;
    }

    public void setCompanyId(Long companyId) {
        this.companyId = companyId;
    }

    public String getDiscription() {
        return discription;
    }

    public void setDiscription(String discription) {
        this.discription = discription;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    private Long companyId;

    @Override
    public String toString() {
        return "Review{" +
                "rating=" + rating +
                ", discription='" + discription + '\'' +
                ", companyId=" + companyId +
                '}';
    }
}

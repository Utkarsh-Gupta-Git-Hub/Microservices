package com.reviewms.reviewms.reviews;


import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReviewServiceImpl implements ReviewService {


    private ReviewRepository reviewRepository;


    public ReviewServiceImpl(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;

    }

    @Override
    public List<Review> getAllReview(Long companyId) {
        return reviewRepository.findByCompanyId(companyId);
    }

    @Override
    public String addReview(Long companyId,Review review) {
        review.setCompanyId(companyId);
        reviewRepository.save(review);
        return "Review added successfully";
    }

    @Override
    public String deleteAllReview() {
        reviewRepository.deleteAll();
        return "All Review are removed";
    }

    @Override
    public Optional<Review> getReviewById(Long id) {
        return reviewRepository.findById(id);
    }

    @Override
    public String deleteReviewById(Long id) {
        reviewRepository.deleteById(id);
        return "Review deleted successfully";
    }

    @Override
    public String updateReview(Long id,Review updatedReview) {
        Review reviews = getReviewById(id).orElse(null);
        if(reviews!=null){
            reviews.setRating(updatedReview.getRating());
            reviews.setRating(updatedReview.getRating());
            reviews.setCompanyId(updatedReview.getCompanyId());
            reviews.setDiscription(updatedReview.getDiscription());
            reviewRepository.save(reviews);
        }
        return "Review updated successfully";
    }
}

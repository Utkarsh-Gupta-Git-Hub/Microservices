package com.reviewms.reviewms.reviews;

import java.util.List;
import java.util.Optional;

public interface ReviewService {

    List<Review> getAllReview(Long companyId);

    String addReview(Long companyId,Review review);

    String deleteAllReview();

    Optional<Review> getReviewById( Long id);

    String deleteReviewById(Long id);

    String updateReview(Long id,Review updatedReview);
}

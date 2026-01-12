package com.reviewms.reviewms.reviews;



import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/review")
public class ReviewController {

    private ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @GetMapping
    public ResponseEntity<List<Review>> getAllreviews(@RequestParam Long companyId){
        return ResponseEntity.ok(reviewService.getAllReview(companyId));
    }

    @PostMapping()
    public ResponseEntity<String> addreview(@RequestParam Long companyId,
                                            @RequestBody Review review){
        return ResponseEntity.ok(reviewService.addReview(companyId,review));
    }

    @DeleteMapping
    public ResponseEntity<String> deleteAll(){
        return ResponseEntity.ok(reviewService.deleteAllReview());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Review> getById(@PathVariable Long id){
       return reviewService.getReviewById(id)
               .map(ResponseEntity::ok)
               .orElseGet(()->ResponseEntity.noContent().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteById(@PathVariable Long id){
        return ResponseEntity.ok(reviewService.deleteReviewById(id));
    }


    @PutMapping("/{id}")
    public ResponseEntity<String> updatereview(@PathVariable Long id,@RequestBody Review updatedReview){
        return ResponseEntity.ok(reviewService.updateReview(id,updatedReview));
    }

}

package com.reviewms.reviewms.reviews;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ReviewRepository extends JpaRepository<Review,Long> {


     Review save(Review review);

    void deleteAll();

    Optional<Review> findById(Long id);

    void deleteById(Long id);

    List<Review> findByCompanyId(Long companyId);

    void deleteAllByCompanyId(Long companyId);
}

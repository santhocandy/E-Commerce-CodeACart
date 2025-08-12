package com.santhosh.CodeACart.Repository;

import com.santhosh.CodeACart.Entity.ProductReview;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductReviewRepository extends JpaRepository<ProductReview,Long> {
}

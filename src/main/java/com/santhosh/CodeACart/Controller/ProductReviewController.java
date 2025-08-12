package com.santhosh.CodeACart.Controller;

import com.santhosh.CodeACart.Dto.ProductReviewDto;
import com.santhosh.CodeACart.Entity.ProductReview;
import com.santhosh.CodeACart.Repository.ProductReviewRepository;
import com.santhosh.CodeACart.Service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/review")
public class ProductReviewController {

    @Autowired
    private ProductService productService;

    @PostMapping("/add")
    public ResponseEntity<?> addReview(@RequestBody @Valid ProductReviewDto reviewDto){
         productService.addReview(reviewDto);
        return ResponseEntity.status(HttpStatus.CREATED).body("Review is Added");
    }
}

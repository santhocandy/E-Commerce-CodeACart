package com.santhosh.CodeACart.Service;

import com.santhosh.CodeACart.Dto.ProductDto;
import com.santhosh.CodeACart.Dto.ProductImageDto;
import com.santhosh.CodeACart.Dto.ProductReviewDto;
import com.santhosh.CodeACart.Entity.Product;
import com.santhosh.CodeACart.Entity.ProductReview;
import com.santhosh.CodeACart.Repository.ProductRepository;
import com.santhosh.CodeACart.Repository.ProductReviewRepository;
import com.santhosh.CodeACart.Specification.ProductSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ProductReviewRepository productReviewRepository;

    public Map<String, Object> getAllProduct(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Product> products = productRepository.findAll(pageable);
        List<ProductDto> productDtos = products.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());

        Map<String, Object> response = new HashMap<>();
        response.put("totalProducts", products.getTotalElements());
        response.put("products", productDtos);
        return response;
    }
    public ProductDto convertToDto(Product product) {
        ProductDto dto = new ProductDto();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setPrice(product.getPrice());
        dto.setDescription(product.getDescription());
        dto.setRatings(product.getRatings());
        dto.setCategory(product.getCategory());
        dto.setSeller(product.getSeller());
        dto.setStock(product.getStock());
        dto.setNoOfReviews(product.getNoOfReviews());

        List<ProductReviewDto> reviewDtos = product.getReviews() == null ? List.of() : product.getReviews().stream().map(review -> {
            ProductReviewDto reviewDto = new ProductReviewDto();
            reviewDto.setProductId(review.getId());
            reviewDto.setComment(review.getComment());
            reviewDto.setRating(review.getRating());
            return reviewDto;
        }).collect(Collectors.toList());
        dto.setReviews(reviewDtos);

        List<ProductImageDto>  imageDtos = product.getImages().stream().map(image -> {
            ProductImageDto imageDto = new ProductImageDto(image.getPublicId());
            return imageDto;
        }).collect(Collectors.toList());

        dto.setImages(imageDtos);

        return dto;
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id).orElseThrow(() ->
                new RuntimeException("ProductId Not Found")
        );
    }

    public List<Product> searchProducts(String category, Double minPrice, Double maxPrice, String keyword, Double ratings,Integer stock) {
        Specification<Product> spec = Specification.where(ProductSpecification.hasCategory(category))
                .and(ProductSpecification.priceBetween(minPrice,maxPrice))
                .and(ProductSpecification.hasKeyword(keyword))
                .and(ProductSpecification.hasMinimumRating(ratings))
                .and(ProductSpecification.hasStock(stock));
        return productRepository.findAll(spec);
    }

    public ProductReview addReview(ProductReviewDto productReviewDto){
        Product product = productRepository.findById(productReviewDto.getProductId())
                .orElseThrow(() -> new RuntimeException("Product is Not Found"));
        ProductReview productReview = new ProductReview();
        productReview.setComment(productReviewDto.getComment());
        productReview.setRating(productReviewDto.getRating());
        productReview.setProduct(product);

        return productReviewRepository.save(productReview);
    }

}
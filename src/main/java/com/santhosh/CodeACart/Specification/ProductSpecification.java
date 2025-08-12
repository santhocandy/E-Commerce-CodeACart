package com.santhosh.CodeACart.Specification;

import com.santhosh.CodeACart.Entity.Product;
import org.springframework.data.jpa.domain.Specification;

public class ProductSpecification {
    public static Specification<Product> hasCategory(String category){
        return (root,query,cb) ->  category  == null ? null : cb.equal(root.get("category"), category);
    }

    public static Specification<Product> priceBetween(Double min, Double max) {
        return (root, query, cb) -> {
            if (min == null && max == null) { return cb.conjunction(); }
            if (min == null) {
                return cb.lessThanOrEqualTo(root.get("price"), max);
            }
            if (max == null) {
                return cb.greaterThanOrEqualTo(root.get("price"), min);
            }
            return cb.between(root.get("price"), min, max);
        };
    }

    public static Specification<Product> hasKeyword(String keyword) {
        return (root, query, cb) -> {
            if (keyword == null || keyword.isEmpty()) return null;
            String pattern = "%" + keyword.toLowerCase() + "%";
            return cb.or(
                    cb.like(cb.lower(root.get("name")), pattern),
                    cb.like(cb.lower(root.get("description")), pattern),
                    cb.like(cb.lower(root.get("seller")), pattern)
            );
        };
    }

    public static Specification<Product> hasMinimumRating(Double rating) {
        return (root, query, cb) -> {
            if (rating == null) return null;
            return cb.greaterThanOrEqualTo(root.get("ratings"), rating);
        };
    }

    public static Specification<Product> hasStock(int inStock) {
        return (root, query, cb) -> {
            if(inStock == 0) return null;
            return cb.greaterThanOrEqualTo(root.get("stock"),inStock);
        };
    }
}

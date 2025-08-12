package com.santhosh.CodeACart.Controller;

import com.santhosh.CodeACart.Entity.Product;
import com.santhosh.CodeACart.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping
    public Map<String,Object> getAllProducts(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10")int size){
        return productService.getAllProduct(page,size);
    }

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable  Long id){
        return productService.getProductById(id);
    }

    @GetMapping("/search")
    public List<Product> searchProducts(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Double ratings,
            @RequestParam(required = false) Integer stock
    ) {
        return productService.searchProducts(category, minPrice, maxPrice, keyword, ratings,stock);
    }
}

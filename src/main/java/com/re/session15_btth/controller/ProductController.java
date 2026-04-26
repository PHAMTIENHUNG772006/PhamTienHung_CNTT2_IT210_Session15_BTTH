package com.re.session15_btth.controller;

import com.re.session15_btth.model.dto.ProductView;
import com.re.session15_btth.model.entity.Product;
import com.re.session15_btth.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping("/category")
    public List<Product> getByCategory(@RequestParam String category) {
        return productService.getByCategory(category);
    }

    @GetMapping("/best-selling")
    public Page<Product> getBestSelling(
            @RequestParam int page,
            @RequestParam int size
    ) {
        return productService.getBestSelling(page, size);
    }

    @GetMapping("/mobile")
    public List<ProductView> getMobile() {
        return productService.getMobileProducts();
    }

    @GetMapping("/search")
    public List<Product> search(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Double min,
            @RequestParam(required = false) Double max
    ) {
        return productService.search(keyword, min, max);
    }
}

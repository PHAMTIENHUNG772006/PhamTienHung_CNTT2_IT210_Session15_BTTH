package com.re.session15_btth.controller;



import com.re.session15_btth.model.entity.Product;
import com.re.session15_btth.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;


@Controller
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductViewController {

    private final ProductService productService;

    @GetMapping
    public String list(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(required = false) String category,
            Model model
    ) {

        if (page < 0) page = 0;

        Page<Product> productPage;

        if (category != null && !category.isEmpty()) {
            List<Product> list = productService.getByCategory(category);
            model.addAttribute("products", list);
            model.addAttribute("category", category);
            return "product/list";
        }

        productPage = productService.getBestSelling(page, 5);

        model.addAttribute("products", productPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", productPage.getTotalPages());

        return "product/list";
    }

    @GetMapping("/search")
    public String search(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Double min,
            @RequestParam(required = false) Double max,
            Model model
    ) {
        try {
            List<Product> list = productService.search(keyword, min, max);
            model.addAttribute("products", list);
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
        }

        return "product/search";
    }

    @GetMapping("/mobile")
    public String mobile(Model model) {
        model.addAttribute("products", productService.getMobileProducts());
        return "product/mobile";
    }
}

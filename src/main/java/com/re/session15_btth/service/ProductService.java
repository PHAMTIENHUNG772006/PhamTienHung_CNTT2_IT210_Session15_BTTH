package com.re.session15_btth.service;

import com.re.session15_btth.model.dto.ProductView;
import com.re.session15_btth.model.entity.Product;
import com.re.session15_btth.model.entity.ProductSpecification;
import com.re.session15_btth.model.entity.Status;
import com.re.session15_btth.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public List<Product> getByCategory(String category) {
        return productRepository.findByCategoryAndStatus(category, Status.ACTIVE);
    }

    public Page<Product> getBestSelling(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return productRepository.findByStatusOrderByPriceDesc(Status.ACTIVE, pageable);
    }


    public List<ProductView> getMobileProducts() {
        return productRepository.findAllProductView();
    }

    public List<Product> search(String keyword, Double min, Double max) {

        if (min != null && max != null && min > max) {
            throw new RuntimeException("Giá không hợp lệ");
        }

        return productRepository.findAll(
                ProductSpecification.search(keyword, min, max)
        );
    }
}
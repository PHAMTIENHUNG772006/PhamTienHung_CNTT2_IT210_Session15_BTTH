package com.re.session15_btth.repository;

import com.re.session15_btth.model.dto.ProductView;
import com.re.session15_btth.model.entity.Product;
import com.re.session15_btth.model.entity.Status;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long>,
        JpaSpecificationExecutor<Product> {

    List<Product> findByCategoryAndStatus(String category, Status status);

    Page<Product> findByStatusOrderByPriceDesc(Status status, Pageable pageable);

    @Query("""
    SELECT p.productName AS productName, p.price AS price 
    FROM Product p 
    WHERE p.status = 'ACTIVE'
""")
    List<ProductView> findAllProductView();
}
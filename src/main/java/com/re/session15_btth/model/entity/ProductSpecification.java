package com.re.session15_btth.model.entity;

import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;


public class ProductSpecification {

    public static Specification<Product> search(String keyword, Double min, Double max) {
        return (root, query, cb) -> {

            List<Predicate> predicates = new ArrayList<>();

            if (keyword != null && !keyword.isEmpty()) {
                predicates.add(cb.like(root.get("productName"), "%" + keyword + "%"));
            }

            if (min != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("price"), min));
            }

            if (max != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("price"), max));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
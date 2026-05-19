package com.it211_ss05_th.repository;

import com.it211_ss05_th.model.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Long> {
}

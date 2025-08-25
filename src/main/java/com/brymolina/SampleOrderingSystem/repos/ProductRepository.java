package com.brymolina.SampleOrderingSystem.repos;

import com.brymolina.SampleOrderingSystem.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {
}

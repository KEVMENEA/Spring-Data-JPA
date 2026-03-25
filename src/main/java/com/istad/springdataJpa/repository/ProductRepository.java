package com.istad.springdataJpa.repository;

import com.istad.springdataJpa.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, String> {

}

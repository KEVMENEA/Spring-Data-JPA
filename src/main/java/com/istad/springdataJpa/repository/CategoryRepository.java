package com.istad.springdataJpa.repository;

import com.istad.springdataJpa.domain.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, String> {

}

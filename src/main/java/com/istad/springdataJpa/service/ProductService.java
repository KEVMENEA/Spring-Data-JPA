package com.istad.springdataJpa.service;

import com.istad.springdataJpa.domain.Product;
import com.istad.springdataJpa.dto.ProductRequest;
import com.istad.springdataJpa.dto.ProductResponse;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ProductService {
        ProductResponse createNew(ProductRequest productRequest);
        Product create(Product product);
        Page<ProductResponse> getAll(int pageNum, int pageSize);
        ProductResponse getById(String id);
        void deleteById(String id);

}

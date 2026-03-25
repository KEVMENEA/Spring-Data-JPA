package com.istad.springdataJpa.dto;

import com.istad.springdataJpa.domain.Category;

import java.math.BigDecimal;

public record ProductResponse(
        String id,
        String name,
        String description,
        BigDecimal price,
        String picture,
        String categoryId

){}
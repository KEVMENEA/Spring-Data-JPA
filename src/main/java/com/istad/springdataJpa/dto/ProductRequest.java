package com.istad.springdataJpa.dto;

import com.istad.springdataJpa.domain.Category;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record ProductRequest(
        @NotBlank(message = "Name is required")
        String name,
        String description,

        @NotNull
        @Positive
        BigDecimal price,

        @Size(max = 255)
        String picture,

        @NotBlank(message = "Category is required")
        @Size(max = 255)
        String categoryId
) {
}

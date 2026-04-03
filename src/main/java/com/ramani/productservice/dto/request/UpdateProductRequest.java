package com.ramani.productservice.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record UpdateProductRequest(
        @Size(max = 255) String name,
        @Size(max = 4000) String description,
        @DecimalMin(value = "0.0", inclusive = false) BigDecimal price,
        @Min(0) Integer stockQuantity,
        @Size(max = 128) String category
) { }

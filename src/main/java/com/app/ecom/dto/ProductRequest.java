package com.app.ecom.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class ProductRequest {
//No need for ProductDTO productDTO in here
    @NotBlank(message = "Product name is required")
    private String name;

    @NotBlank(message = "Product description is required")
    private String prodDesc;


    @NotNull(message = "Price is required")
    @Positive(message = "Price must be greater than 0")
    private BigDecimal price;

    @NotNull(message = "Stock amount is required")
    @PositiveOrZero(message = "Stock cannot be negative")
    private Integer prodStock;

    @NotBlank(message = "Product category is required")
    private String category;

//Instead have an image coded in if one is not provided????
    @NotBlank(message = "Product image url cannot be blank")
    private String imageUrl;

//Is already set to true so may not need to require some kind of input
    private Boolean inStock;
}

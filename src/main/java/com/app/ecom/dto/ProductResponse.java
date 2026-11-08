package com.app.ecom.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class ProductResponse {
    private Long id;
    private String name;
    private String prodDesc;
    private BigDecimal price;
    private Integer prodStock;
    private String category;
    private String imageUrl;
    private boolean inStock;
}

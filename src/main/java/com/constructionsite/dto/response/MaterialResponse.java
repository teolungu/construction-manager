package com.constructionsite.dto.response;

import lombok.Data;

import java.util.UUID;
import java.math.BigDecimal;

@Data
public class MaterialResponse {
    private UUID id;
    private String name;
    private String unit;
    private BigDecimal pricePerUnit;
}
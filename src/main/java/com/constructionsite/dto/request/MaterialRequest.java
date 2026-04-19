package com.constructionsite.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class MaterialRequest {
    @NotBlank
    private String name;
    @NotBlank
    private String unit;
    @NotNull
    private BigDecimal pricePerUnit;
}
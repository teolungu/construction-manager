package com.constructionsite.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;
import java.math.BigDecimal;

@Data
public class SiteMaterialRequest {
    @NotNull
    private UUID siteId;
    @NotNull
    private UUID materialId;
    @NotNull
    private BigDecimal quantityUsed;
}
package com.constructionsite.dto.response;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;
import java.math.BigDecimal;

@Data
public class SiteMaterialResponse {
    private UUID id;
    private UUID siteId;
    private String siteName;
    private UUID materialId;
    private String materialName;
    private BigDecimal quantityUsed;
    private LocalDateTime usedAt;
}
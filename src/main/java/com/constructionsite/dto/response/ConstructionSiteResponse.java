package com.constructionsite.dto.response;

import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
public class ConstructionSiteResponse {
    private UUID id;
    private String name;
    private String address;
    private String status;
    private LocalDate startDate;
    private LocalDate endDate;
    private UUID managerId;
    private String managerUsername;
}
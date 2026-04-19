package com.constructionsite.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
public class ConstructionSiteRequest {
    @NotBlank
    private String name;
    @NotBlank
    private String address;
    @NotNull
    private String status;
    private LocalDate startDate;
    private LocalDate endDate;
    private UUID managerId;
}
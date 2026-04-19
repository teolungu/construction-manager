package com.constructionsite.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
public class TaskRequest {
    @NotBlank
    private String title;
    private String description;
    @NotNull
    private String status;
    private LocalDate deadline;
    @NotNull
    private UUID siteId;
    private UUID assignedWorkerId;
}
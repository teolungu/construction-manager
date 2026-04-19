package com.constructionsite.dto.response;

import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
public class TaskResponse {
    private UUID id;
    private String title;
    private String description;
    private String status;
    private LocalDate deadline;
    private UUID siteId;
    private String siteName;
    private UUID assignedWorkerId;
    private String assignedWorkerName;
}
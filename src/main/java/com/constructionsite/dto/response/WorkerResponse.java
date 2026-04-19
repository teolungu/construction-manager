package com.constructionsite.dto.response;

import lombok.Data;

import java.util.UUID;

@Data
public class WorkerResponse {
    private UUID id;
    private String firstName;
    private String lastName;
    private String specialization;
    private String phone;
    private UUID userId;
}
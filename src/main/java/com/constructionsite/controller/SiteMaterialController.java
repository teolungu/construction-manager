package com.constructionsite.controller;

import com.constructionsite.dto.request.SiteMaterialRequest;
import com.constructionsite.dto.response.SiteMaterialResponse;
import com.constructionsite.service.SiteMaterialService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/site-materials")
@RequiredArgsConstructor
public class SiteMaterialController {

    private final SiteMaterialService siteMaterialService;

    @GetMapping("/site/{siteId}")
    public ResponseEntity<List<SiteMaterialResponse>> getBySite(@PathVariable UUID siteId) {
        return ResponseEntity.ok(siteMaterialService.getBySite(siteId));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public ResponseEntity<SiteMaterialResponse> create(@Valid @RequestBody SiteMaterialRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(siteMaterialService.create(request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        siteMaterialService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
package com.constructionsite.controller;

import com.constructionsite.dto.request.ConstructionSiteRequest;
import com.constructionsite.dto.response.ConstructionSiteResponse;
import com.constructionsite.service.ConstructionSiteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/sites")
@RequiredArgsConstructor
public class ConstructionSiteController {

    private final ConstructionSiteService siteService;

    @GetMapping
    public ResponseEntity<List<ConstructionSiteResponse>> getAll() {
        return ResponseEntity.ok(siteService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ConstructionSiteResponse> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(siteService.getById(id));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<ConstructionSiteResponse>> getByStatus(@PathVariable String status) {
        return ResponseEntity.ok(siteService.getByStatus(status));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public ResponseEntity<ConstructionSiteResponse> create(@Valid @RequestBody ConstructionSiteRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(siteService.create(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public ResponseEntity<ConstructionSiteResponse> update(@PathVariable UUID id,
                                                           @Valid @RequestBody ConstructionSiteRequest request) {
        return ResponseEntity.ok(siteService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        siteService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
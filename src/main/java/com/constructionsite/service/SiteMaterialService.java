package com.constructionsite.service;

import com.constructionsite.dto.request.SiteMaterialRequest;
import com.constructionsite.dto.response.SiteMaterialResponse;
import com.constructionsite.entity.ConstructionSite;
import com.constructionsite.entity.Material;
import com.constructionsite.entity.SiteMaterial;
import com.constructionsite.exception.ResourceNotFoundException;
import com.constructionsite.repository.ConstructionSiteRepository;
import com.constructionsite.repository.MaterialRepository;
import com.constructionsite.repository.SiteMaterialRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SiteMaterialService {

    private final SiteMaterialRepository siteMaterialRepository;
    private final ConstructionSiteRepository siteRepository;
    private final MaterialRepository materialRepository;

    public List<SiteMaterialResponse> getBySite(UUID siteId) {
        return siteMaterialRepository.findBySiteId(siteId).stream()
                .map(this::toResponse).collect(Collectors.toList());
    }

    public SiteMaterialResponse create(SiteMaterialRequest request) {
        ConstructionSite site = siteRepository.findById(request.getSiteId())
                .orElseThrow(() -> new ResourceNotFoundException("Site not found"));
        Material material = materialRepository.findById(request.getMaterialId())
                .orElseThrow(() -> new ResourceNotFoundException("Material not found"));

        SiteMaterial siteMaterial = SiteMaterial.builder()
                .site(site)
                .material(material)
                .quantityUsed(request.getQuantityUsed())
                .build();

        return toResponse(siteMaterialRepository.save(siteMaterial));
    }

    public void delete(UUID id) {
        SiteMaterial sm = siteMaterialRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("SiteMaterial not found"));
        siteMaterialRepository.delete(sm);
    }

    private SiteMaterialResponse toResponse(SiteMaterial sm) {
        SiteMaterialResponse response = new SiteMaterialResponse();
        response.setId(sm.getId());
        response.setSiteId(sm.getSite().getId());
        response.setSiteName(sm.getSite().getName());
        response.setMaterialId(sm.getMaterial().getId());
        response.setMaterialName(sm.getMaterial().getName());
        response.setQuantityUsed(sm.getQuantityUsed());
        response.setUsedAt(sm.getUsedAt());
        return response;
    }
}
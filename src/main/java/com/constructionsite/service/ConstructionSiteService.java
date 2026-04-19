package com.constructionsite.service;

import com.constructionsite.dto.request.ConstructionSiteRequest;
import com.constructionsite.dto.response.ConstructionSiteResponse;
import com.constructionsite.entity.ConstructionSite;
import com.constructionsite.entity.User;
import com.constructionsite.exception.ResourceNotFoundException;
import com.constructionsite.repository.ConstructionSiteRepository;
import com.constructionsite.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ConstructionSiteService {

    private final ConstructionSiteRepository siteRepository;
    private final UserRepository userRepository;

    public List<ConstructionSiteResponse> getAll() {
        return siteRepository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public ConstructionSiteResponse getById(UUID id) {
        return toResponse(findById(id));
    }

    public List<ConstructionSiteResponse> getByStatus(String status) {
        return siteRepository.findByStatus(ConstructionSite.Status.valueOf(status))
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    public ConstructionSiteResponse create(ConstructionSiteRequest request) {
        User manager = userRepository.findById(request.getManagerId())
                .orElseThrow(() -> new ResourceNotFoundException("Manager not found"));

        ConstructionSite site = ConstructionSite.builder()
                .name(request.getName())
                .address(request.getAddress())
                .status(ConstructionSite.Status.valueOf(request.getStatus()))
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .manager(manager)
                .build();

        return toResponse(siteRepository.save(site));
    }

    public ConstructionSiteResponse update(UUID id, ConstructionSiteRequest request) {
        ConstructionSite site = findById(id);

        site.setName(request.getName());
        site.setAddress(request.getAddress());
        site.setStatus(ConstructionSite.Status.valueOf(request.getStatus()));
        site.setStartDate(request.getStartDate());
        site.setEndDate(request.getEndDate());

        if (request.getManagerId() != null) {
            User manager = userRepository.findById(request.getManagerId())
                    .orElseThrow(() -> new ResourceNotFoundException("Manager not found"));
            site.setManager(manager);
        }

        return toResponse(siteRepository.save(site));
    }

    public void delete(UUID id) {
        siteRepository.delete(findById(id));
    }

    private ConstructionSite findById(UUID id) {
        return siteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Site not found with id: " + id));
    }

    private ConstructionSiteResponse toResponse(ConstructionSite site) {
        ConstructionSiteResponse response = new ConstructionSiteResponse();
        response.setId(site.getId());
        response.setName(site.getName());
        response.setAddress(site.getAddress());
        response.setStatus(site.getStatus().name());
        response.setStartDate(site.getStartDate());
        response.setEndDate(site.getEndDate());
        if (site.getManager() != null) {
            response.setManagerId(site.getManager().getId());
            response.setManagerUsername(site.getManager().getUsername());
        }
        return response;
    }
}
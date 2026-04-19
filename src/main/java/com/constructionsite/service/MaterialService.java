package com.constructionsite.service;

import com.constructionsite.dto.request.MaterialRequest;
import com.constructionsite.dto.response.MaterialResponse;
import com.constructionsite.entity.Material;
import com.constructionsite.exception.ResourceNotFoundException;
import com.constructionsite.repository.MaterialRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MaterialService {

    private final MaterialRepository materialRepository;

    public List<MaterialResponse> getAll() {
        return materialRepository.findAll().stream()
                .map(this::toResponse).collect(Collectors.toList());
    }

    public MaterialResponse getById(UUID id) {
        return toResponse(findById(id));
    }

    public MaterialResponse create(MaterialRequest request) {
        Material material = Material.builder()
                .name(request.getName())
                .unit(request.getUnit())
                .pricePerUnit(request.getPricePerUnit())
                .build();
        return toResponse(materialRepository.save(material));
    }

    public MaterialResponse update(UUID id, MaterialRequest request) {
        Material material = findById(id);
        material.setName(request.getName());
        material.setUnit(request.getUnit());
        material.setPricePerUnit(request.getPricePerUnit());
        return toResponse(materialRepository.save(material));
    }

    public void delete(UUID id) {
        materialRepository.delete(findById(id));
    }

    private Material findById(UUID id) {
        return materialRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Material not found with id: " + id));
    }

    private MaterialResponse toResponse(Material material) {
        MaterialResponse response = new MaterialResponse();
        response.setId(material.getId());
        response.setName(material.getName());
        response.setUnit(material.getUnit());
        response.setPricePerUnit(material.getPricePerUnit());
        return response;
    }
}
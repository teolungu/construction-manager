package com.constructionsite.controller;

import com.constructionsite.dto.response.WorkerResponse;
import com.constructionsite.entity.Worker;
import com.constructionsite.exception.ResourceNotFoundException;
import com.constructionsite.repository.WorkerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/workers")
@RequiredArgsConstructor
public class WorkerController {

    private final WorkerRepository workerRepository;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public ResponseEntity<List<WorkerResponse>> getAll() {
        List<WorkerResponse> workers = workerRepository.findAll()
                .stream().map(this::toResponse).collect(Collectors.toList());
        return ResponseEntity.ok(workers);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public ResponseEntity<WorkerResponse> getById(@PathVariable UUID id) {
        Worker worker = workerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Worker not found with id: " + id));
        return ResponseEntity.ok(toResponse(worker));
    }

    @GetMapping("/specialization/{specialization}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public ResponseEntity<List<WorkerResponse>> getBySpecialization(@PathVariable String specialization) {
        List<WorkerResponse> workers = workerRepository.findBySpecialization(specialization)
                .stream().map(this::toResponse).collect(Collectors.toList());
        return ResponseEntity.ok(workers);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        Worker worker = workerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Worker not found with id: " + id));
        workerRepository.delete(worker);
        return ResponseEntity.noContent().build();
    }

    private WorkerResponse toResponse(Worker worker) {
        WorkerResponse response = new WorkerResponse();
        response.setId(worker.getId());
        response.setFirstName(worker.getFirstName());
        response.setLastName(worker.getLastName());
        response.setSpecialization(worker.getSpecialization());
        response.setPhone(worker.getPhone());
        if (worker.getUser() != null) {
            response.setUserId(worker.getUser().getId());
        }
        return response;
    }
}
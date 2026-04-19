package com.constructionsite.service;

import com.constructionsite.dto.request.TaskRequest;
import com.constructionsite.dto.response.TaskResponse;
import com.constructionsite.entity.ConstructionSite;
import com.constructionsite.entity.Task;
import com.constructionsite.entity.Worker;
import com.constructionsite.exception.ResourceNotFoundException;
import com.constructionsite.repository.ConstructionSiteRepository;
import com.constructionsite.repository.TaskRepository;
import com.constructionsite.repository.WorkerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final ConstructionSiteRepository siteRepository;
    private final WorkerRepository workerRepository;

    public List<TaskResponse> getAll() {
        return taskRepository.findAll().stream()
                .map(this::toResponse).collect(Collectors.toList());
    }

    public TaskResponse getById(UUID id) {
        return toResponse(findById(id));
    }

    public List<TaskResponse> getBySite(UUID siteId) {
        return taskRepository.findBySiteId(siteId).stream()
                .map(this::toResponse).collect(Collectors.toList());
    }

    public List<TaskResponse> getByWorker(UUID workerId) {
        return taskRepository.findByAssignedWorkerId(workerId).stream()
                .map(this::toResponse).collect(Collectors.toList());
    }

    public TaskResponse create(TaskRequest request) {
        ConstructionSite site = siteRepository.findById(request.getSiteId())
                .orElseThrow(() -> new ResourceNotFoundException("Site not found"));

        Task task = Task.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .status(Task.Status.valueOf(request.getStatus()))
                .deadline(request.getDeadline())
                .site(site)
                .build();

        if (request.getAssignedWorkerId() != null) {
            Worker worker = workerRepository.findById(request.getAssignedWorkerId())
                    .orElseThrow(() -> new ResourceNotFoundException("Worker not found"));
            task.setAssignedWorker(worker);
        }

        return toResponse(taskRepository.save(task));
    }

    public TaskResponse update(UUID id, TaskRequest request) {
        Task task = findById(id);
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setStatus(Task.Status.valueOf(request.getStatus()));
        task.setDeadline(request.getDeadline());

        if (request.getAssignedWorkerId() != null) {
            Worker worker = workerRepository.findById(request.getAssignedWorkerId())
                    .orElseThrow(() -> new ResourceNotFoundException("Worker not found"));
            task.setAssignedWorker(worker);
        }

        return toResponse(taskRepository.save(task));
    }

    public void delete(UUID id) {
        taskRepository.delete(findById(id));
    }

    private Task findById(UUID id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));
    }

    private TaskResponse toResponse(Task task) {
        TaskResponse response = new TaskResponse();
        response.setId(task.getId());
        response.setTitle(task.getTitle());
        response.setDescription(task.getDescription());
        response.setStatus(task.getStatus().name());
        response.setDeadline(task.getDeadline());
        if (task.getSite() != null) {
            response.setSiteId(task.getSite().getId());
            response.setSiteName(task.getSite().getName());
        }
        if (task.getAssignedWorker() != null) {
            response.setAssignedWorkerId(task.getAssignedWorker().getId());
            response.setAssignedWorkerName(
                    task.getAssignedWorker().getFirstName() + " " +
                    task.getAssignedWorker().getLastName());
        }
        return response;
    }
}
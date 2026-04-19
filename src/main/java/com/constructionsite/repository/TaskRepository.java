package com.constructionsite.repository;

import com.constructionsite.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface TaskRepository extends JpaRepository<Task, UUID> {
    List<Task> findBySiteId(UUID siteId);
    List<Task> findByAssignedWorkerId(UUID workerId);

    @Query("SELECT t FROM Task t WHERE t.site.id = :siteId AND t.status = :status")
    List<Task> findBySiteIdAndStatus(UUID siteId, Task.Status status);
}
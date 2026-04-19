package com.constructionsite.repository;

import com.constructionsite.entity.Worker;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface WorkerRepository extends JpaRepository<Worker, UUID> {
    Optional<Worker> findByUserId(UUID userId);

    @Query("SELECT w FROM Worker w WHERE w.specialization = :specialization")
    List<Worker> findBySpecialization(String specialization);
}
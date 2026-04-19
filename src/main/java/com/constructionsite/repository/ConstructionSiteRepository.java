package com.constructionsite.repository;

import com.constructionsite.entity.ConstructionSite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ConstructionSiteRepository extends JpaRepository<ConstructionSite, UUID> {
    List<ConstructionSite> findByManagerId(UUID managerId);

    @Query("SELECT s FROM ConstructionSite s WHERE s.status = :status")
    List<ConstructionSite> findByStatus(ConstructionSite.Status status);
}
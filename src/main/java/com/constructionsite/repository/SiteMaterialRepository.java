package com.constructionsite.repository;

import com.constructionsite.entity.SiteMaterial;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface SiteMaterialRepository extends JpaRepository<SiteMaterial, UUID> {
    List<SiteMaterial> findBySiteId(UUID siteId);
    List<SiteMaterial> findByMaterialId(UUID materialId);

    @Query("SELECT sm FROM SiteMaterial sm WHERE sm.site.id = :siteId AND sm.material.id = :materialId")
    List<SiteMaterial> findBySiteIdAndMaterialId(UUID siteId, UUID materialId);
}   
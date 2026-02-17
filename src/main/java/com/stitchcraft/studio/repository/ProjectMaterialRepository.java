package com.stitchcraft.studio.repository;

import com.stitchcraft.studio.model.ProjectMaterial;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectMaterialRepository extends JpaRepository<ProjectMaterial, Long> {

    List<ProjectMaterial> findByProjectId(Long projectId);

    List<ProjectMaterial> findByMaterialTypeAndMaterialId(String materialType, Long materialId);
}

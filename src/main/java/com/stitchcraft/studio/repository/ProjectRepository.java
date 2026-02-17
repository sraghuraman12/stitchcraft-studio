package com.stitchcraft.studio.repository;

import com.stitchcraft.studio.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {

    List<Project> findByOrderId(Long orderId);

    List<Project> findByStatus(String status);

    List<Project> findByDesignId(Long designId);
}

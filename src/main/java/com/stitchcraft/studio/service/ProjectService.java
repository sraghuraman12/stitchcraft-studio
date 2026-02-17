package com.stitchcraft.studio.service;

import com.stitchcraft.studio.exception.ResourceNotFoundException;
import com.stitchcraft.studio.model.Project;
import com.stitchcraft.studio.model.ProjectMaterial;
import com.stitchcraft.studio.repository.ProjectMaterialRepository;
import com.stitchcraft.studio.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service for managing projects and project materials
 */
@Service
@RequiredArgsConstructor
@Transactional
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final ProjectMaterialRepository projectMaterialRepository;

    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    public Project getProjectById(Long id) {
        return projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project", id));
    }

    public Project saveProject(Project project) {
        return projectRepository.save(project);
    }

    public void deleteProject(Long id) {
        if (!projectRepository.existsById(id)) {
            throw new ResourceNotFoundException("Project", id);
        }
        projectRepository.deleteById(id);
    }

    public List<Project> getProjectsByOrder(Long orderId) {
        return projectRepository.findByOrderId(orderId);
    }

    public List<ProjectMaterial> getProjectMaterials(Long projectId) {
        return projectMaterialRepository.findByProjectId(projectId);
    }

    public ProjectMaterial saveProjectMaterial(ProjectMaterial projectMaterial) {
        return projectMaterialRepository.save(projectMaterial);
    }
}

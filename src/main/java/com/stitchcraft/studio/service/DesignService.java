package com.stitchcraft.studio.service;

import com.stitchcraft.studio.exception.ResourceNotFoundException;
import com.stitchcraft.studio.model.Design;
import com.stitchcraft.studio.repository.DesignRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service for managing designs
 */
@Service
@RequiredArgsConstructor
@Transactional
public class DesignService {

    private final DesignRepository designRepository;

    public List<Design> getAllDesigns() {
        return designRepository.findAll();
    }

    public Design getDesignById(Long id) {
        return designRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Design", id));
    }

    public Design saveDesign(Design design) {
        return designRepository.save(design);
    }

    public void deleteDesign(Long id) {
        if (!designRepository.existsById(id)) {
            throw new ResourceNotFoundException("Design", id);
        }
        designRepository.deleteById(id);
    }

    public List<Design> getDesignsByCategory(String category) {
        return designRepository.findByCategory(category);
    }

    public List<Design> getDesignsByComplexity(String complexity) {
        return designRepository.findByComplexity(complexity);
    }
}

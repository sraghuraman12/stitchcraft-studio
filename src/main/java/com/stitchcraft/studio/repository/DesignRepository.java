package com.stitchcraft.studio.repository;

import com.stitchcraft.studio.model.Design;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DesignRepository extends JpaRepository<Design, Long> {

    List<Design> findByCategory(String category);

    List<Design> findByComplexity(String complexity);
}

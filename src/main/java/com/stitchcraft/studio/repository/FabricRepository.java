package com.stitchcraft.studio.repository;

import com.stitchcraft.studio.model.Fabric;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface FabricRepository extends JpaRepository<Fabric, Long> {

    List<Fabric> findByType(String type);

    List<Fabric> findByColor(String color);

    @Query("SELECT f FROM Fabric f WHERE f.quantityYards < :threshold")
    List<Fabric> findLowStock(BigDecimal threshold);

    List<Fabric> findByLocation(String location);
}

package com.stitchcraft.studio.repository;

import com.stitchcraft.studio.model.Supply;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SupplyRepository extends JpaRepository<Supply, Long> {

    List<Supply> findByCategory(String category);

    @Query("SELECT s FROM Supply s WHERE s.quantity < :threshold")
    List<Supply> findLowStock(int threshold);

    List<Supply> findByLocation(String location);
}

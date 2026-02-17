package com.stitchcraft.studio.repository;

import com.stitchcraft.studio.model.Thread;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ThreadRepository extends JpaRepository<Thread, Long> {

    List<Thread> findByBrand(String brand);

    List<Thread> findByColorName(String colorName);

    @Query("SELECT t FROM Thread t WHERE t.quantitySpools < :threshold")
    List<Thread> findLowStock(int threshold);

    List<Thread> findByLocation(String location);
}

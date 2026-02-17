package com.stitchcraft.studio.service;

import com.stitchcraft.studio.exception.ResourceNotFoundException;
import com.stitchcraft.studio.model.Fabric;
import com.stitchcraft.studio.model.Supply;
import com.stitchcraft.studio.model.Thread;
import com.stitchcraft.studio.repository.FabricRepository;
import com.stitchcraft.studio.repository.SupplyRepository;
import com.stitchcraft.studio.repository.ThreadRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

/**
 * Service for managing inventory (fabrics, threads, supplies)
 */
@Service
@RequiredArgsConstructor
@Transactional
public class InventoryService {

    private final FabricRepository fabricRepository;
    private final ThreadRepository threadRepository;
    private final SupplyRepository supplyRepository;

    // Fabric operations
    public List<Fabric> getAllFabrics() {
        return fabricRepository.findAll();
    }

    public Fabric getFabricById(Long id) {
        return fabricRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Fabric", id));
    }

    public Fabric saveFabric(Fabric fabric) {
        return fabricRepository.save(fabric);
    }

    public void deleteFabric(Long id) {
        if (!fabricRepository.existsById(id)) {
            throw new ResourceNotFoundException("Fabric", id);
        }
        fabricRepository.deleteById(id);
    }

    public List<Fabric> getLowStockFabrics(BigDecimal threshold) {
        return fabricRepository.findLowStock(threshold);
    }

    // Thread operations
    public List<Thread> getAllThreads() {
        return threadRepository.findAll();
    }

    public Thread getThreadById(Long id) {
        return threadRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Thread", id));
    }

    public Thread saveThread(Thread thread) {
        return threadRepository.save(thread);
    }

    public void deleteThread(Long id) {
        if (!threadRepository.existsById(id)) {
            throw new ResourceNotFoundException("Thread", id);
        }
        threadRepository.deleteById(id);
    }

    public List<Thread> getLowStockThreads(int threshold) {
        return threadRepository.findLowStock(threshold);
    }

    // Supply operations
    public List<Supply> getAllSupplies() {
        return supplyRepository.findAll();
    }

    public Supply getSupplyById(Long id) {
        return supplyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Supply", id));
    }

    public Supply saveSupply(Supply supply) {
        return supplyRepository.save(supply);
    }

    public void deleteSupply(Long id) {
        if (!supplyRepository.existsById(id)) {
            throw new ResourceNotFoundException("Supply", id);
        }
        supplyRepository.deleteById(id);
    }

    public List<Supply> getLowStockSupplies(int threshold) {
        return supplyRepository.findLowStock(threshold);
    }
}

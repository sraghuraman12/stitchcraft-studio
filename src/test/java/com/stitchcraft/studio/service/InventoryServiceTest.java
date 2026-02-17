package com.stitchcraft.studio.service;

import com.stitchcraft.studio.model.Fabric;
import com.stitchcraft.studio.repository.FabricRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class InventoryServiceTest {

    @Mock
    private FabricRepository fabricRepository;

    @InjectMocks
    private InventoryService inventoryService;

    @Test
    void getAllFabrics_ShouldReturnAllFabrics() {
        // Arrange
        Fabric fabric1 = new Fabric();
        fabric1.setId(1L);
        fabric1.setName("Red Fleece");

        Fabric fabric2 = new Fabric();
        fabric2.setId(2L);
        fabric2.setName("Blue Cotton");

        when(fabricRepository.findAll()).thenReturn(Arrays.asList(fabric1, fabric2));

        // Act
        List<Fabric> fabrics = inventoryService.getAllFabrics();

        // Assert
        assertEquals(2, fabrics.size());
        verify(fabricRepository, times(1)).findAll();
    }

    @Test
    void getLowStockFabrics_ShouldReturnLowStockItems() {
        // Arrange
        BigDecimal threshold = new BigDecimal("2.0");
        Fabric lowStockFabric = new Fabric();
        lowStockFabric.setId(1L);
        lowStockFabric.setName("Purple Vinyl");
        lowStockFabric.setQuantityYards(new BigDecimal("1.5"));

        when(fabricRepository.findLowStock(threshold)).thenReturn(Arrays.asList(lowStockFabric));

        // Act
        List<Fabric> lowStock = inventoryService.getLowStockFabrics(threshold);

        // Assert
        assertEquals(1, lowStock.size());
        assertEquals("Purple Vinyl", lowStock.get(0).getName());
    }
}

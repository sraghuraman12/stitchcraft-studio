package com.stitchcraft.studio.controller;

import com.stitchcraft.studio.model.Fabric;
import com.stitchcraft.studio.model.Supply;
import com.stitchcraft.studio.model.Thread;
import com.stitchcraft.studio.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller for inventory management (fabrics, threads, supplies)
 */
@Controller
@RequestMapping("/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    // Fabrics
    @GetMapping("/fabrics")
    public String fabricsPage(Model model) {
        model.addAttribute("fabrics", inventoryService.getAllFabrics());
        return "inventory/fabrics";
    }

    @PostMapping("/fabrics")
    @ResponseBody
    public ResponseEntity<Fabric> saveFabric(@RequestBody Fabric fabric) {
        return ResponseEntity.ok(inventoryService.saveFabric(fabric));
    }

    @GetMapping("/fabrics/{id}")
    @ResponseBody
    public ResponseEntity<Fabric> getFabric(@PathVariable Long id) {
        return ResponseEntity.ok(inventoryService.getFabricById(id));
    }

    @DeleteMapping("/fabrics/{id}")
    @ResponseBody
    public ResponseEntity<Void> deleteFabric(@PathVariable Long id) {
        inventoryService.deleteFabric(id);
        return ResponseEntity.ok().build();
    }

    // Threads
    @GetMapping("/threads")
    public String threadsPage(Model model) {
        model.addAttribute("threads", inventoryService.getAllThreads());
        return "inventory/threads";
    }

    @PostMapping("/threads")
    @ResponseBody
    public ResponseEntity<Thread> saveThread(@RequestBody Thread thread) {
        return ResponseEntity.ok(inventoryService.saveThread(thread));
    }

    @GetMapping("/threads/{id}")
    @ResponseBody
    public ResponseEntity<Thread> getThread(@PathVariable Long id) {
        return ResponseEntity.ok(inventoryService.getThreadById(id));
    }

    @DeleteMapping("/threads/{id}")
    @ResponseBody
    public ResponseEntity<Void> deleteThread(@PathVariable Long id) {
        inventoryService.deleteThread(id);
        return ResponseEntity.ok().build();
    }

    // Supplies
    @GetMapping("/supplies")
    public String suppliesPage(Model model) {
        model.addAttribute("supplies", inventoryService.getAllSupplies());
        return "inventory/supplies";
    }

    @PostMapping("/supplies")
    @ResponseBody
    public ResponseEntity<Supply> saveSupply(@RequestBody Supply supply) {
        return ResponseEntity.ok(inventoryService.saveSupply(supply));
    }

    @GetMapping("/supplies/{id}")
    @ResponseBody
    public ResponseEntity<Supply> getSupply(@PathVariable Long id) {
        return ResponseEntity.ok(inventoryService.getSupplyById(id));
    }

    @DeleteMapping("/supplies/{id}")
    @ResponseBody
    public ResponseEntity<Void> deleteSupply(@PathVariable Long id) {
        inventoryService.deleteSupply(id);
        return ResponseEntity.ok().build();
    }

    // API endpoints for JSON responses
    @GetMapping("/api/fabrics")
    @ResponseBody
    public ResponseEntity<List<Fabric>> getAllFabrics() {
        return ResponseEntity.ok(inventoryService.getAllFabrics());
    }

    @GetMapping("/api/threads")
    @ResponseBody
    public ResponseEntity<List<Thread>> getAllThreads() {
        return ResponseEntity.ok(inventoryService.getAllThreads());
    }

    @GetMapping("/api/supplies")
    @ResponseBody
    public ResponseEntity<List<Supply>> getAllSupplies() {
        return ResponseEntity.ok(inventoryService.getAllSupplies());
    }
}

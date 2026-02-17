package com.stitchcraft.studio.controller;

import com.stitchcraft.studio.model.Design;
import com.stitchcraft.studio.service.DesignService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller for design library management
 */
@Controller
@RequestMapping("/designs")
@RequiredArgsConstructor
public class DesignController {

    private final DesignService designService;

    @GetMapping
    public String designsPage(Model model) {
        model.addAttribute("designs", designService.getAllDesigns());
        return "designs/library";
    }

    @GetMapping("/upload")
    public String uploadPage() {
        return "designs/upload";
    }

    @PostMapping
    @ResponseBody
    public ResponseEntity<Design> saveDesign(@RequestBody Design design) {
        return ResponseEntity.ok(designService.saveDesign(design));
    }

    @GetMapping("/{id}")
    @ResponseBody
    public ResponseEntity<Design> getDesign(@PathVariable Long id) {
        return ResponseEntity.ok(designService.getDesignById(id));
    }

    @DeleteMapping("/{id}")
    @ResponseBody
    public ResponseEntity<Void> deleteDesign(@PathVariable Long id) {
        designService.deleteDesign(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/api/all")
    @ResponseBody
    public ResponseEntity<List<Design>> getAllDesigns() {
        return ResponseEntity.ok(designService.getAllDesigns());
    }

    @GetMapping("/api/category/{category}")
    @ResponseBody
    public ResponseEntity<List<Design>> getDesignsByCategory(@PathVariable String category) {
        return ResponseEntity.ok(designService.getDesignsByCategory(category));
    }
}

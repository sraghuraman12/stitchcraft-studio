package com.stitchcraft.studio.controller;

import com.stitchcraft.studio.agent.AgentOrchestrator;
import com.stitchcraft.studio.agent.AgentResult;
import com.stitchcraft.studio.agent.AgentTask;
import com.stitchcraft.studio.service.InventoryService;
import com.stitchcraft.studio.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/**
 * Controller for dashboard and main navigation
 */
@Controller
@RequiredArgsConstructor
public class DashboardController {

    private final InventoryService inventoryService;
    private final OrderService orderService;
    private final AgentOrchestrator agentOrchestrator;

    @GetMapping("/")
    public String dashboard(Model model) {
        // Get summary data for dashboard
        model.addAttribute("fabricCount", inventoryService.getAllFabrics().size());
        model.addAttribute("threadCount", inventoryService.getAllThreads().size());
        model.addAttribute("supplyCount", inventoryService.getAllSupplies().size());
        model.addAttribute("pendingOrders", orderService.getOrdersByStatus("pending").size());
        model.addAttribute("inProgressOrders", orderService.getOrdersByStatus("in_progress").size());
        model.addAttribute("lowStockFabrics", inventoryService.getLowStockFabrics(new BigDecimal("2.0")).size());
        model.addAttribute("lowStockThreads", inventoryService.getLowStockThreads(3).size());

        return "dashboard";
    }

    /**
     * API Endpoints for AI Agent Interactions
     */

    @PostMapping("/api/agents/inventory-check")
    @ResponseBody
    public AgentResult checkInventory() {
        AgentTask task = AgentTask.builder()
            .agentType("inventory")
            .operation("check_stock")
            .build();

        return agentOrchestrator.executeTask(task);
    }

    @PostMapping("/api/agents/generate-report")
    @ResponseBody
    public AgentResult generateReport(@RequestBody(required = false) Map<String, Object> params) {
        if (params == null) {
            params = new HashMap<>();
            // Default to last 30 days
            params.put("report_type", "full");
        }

        AgentTask task = AgentTask.builder()
            .agentType("report")
            .operation("sales_report")
            .parameters(params)
            .build();

        return agentOrchestrator.executeTask(task);
    }

    @PostMapping("/api/agents/optimize-order")
    @ResponseBody
    public AgentResult optimizeOrder(@RequestBody Map<String, Object> params) {
        AgentTask task = AgentTask.builder()
            .agentType("order")
            .operation("calculate_price")
            .parameters(params)
            .build();

        return agentOrchestrator.executeTask(task);
    }

    @PostMapping("/api/agents/suggest-design")
    @ResponseBody
    public AgentResult suggestDesign(@RequestBody Map<String, Object> params) {
        AgentTask task = AgentTask.builder()
            .agentType("design")
            .operation("suggest_designs")
            .parameters(params)
            .build();

        return agentOrchestrator.executeTask(task);
    }

    @PostMapping("/api/agents/customer-insights")
    @ResponseBody
    public AgentResult customerInsights(@RequestBody Map<String, Object> params) {
        AgentTask task = AgentTask.builder()
            .agentType("customer")
            .operation("analyze_customer")
            .parameters(params)
            .build();

        return agentOrchestrator.executeTask(task);
    }

    @GetMapping("/api/dashboard/stats")
    @ResponseBody
    public Map<String, Object> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("fabricCount", inventoryService.getAllFabrics().size());
        stats.put("threadCount", inventoryService.getAllThreads().size());
        stats.put("orderCount", orderService.getOrdersByStatus("pending").size() +
                                orderService.getOrdersByStatus("in_progress").size());
        return stats;
    }
}

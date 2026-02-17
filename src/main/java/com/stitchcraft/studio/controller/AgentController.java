package com.stitchcraft.studio.controller;

import com.stitchcraft.studio.agent.AgentOrchestrator;
import com.stitchcraft.studio.agent.AgentResult;
import com.stitchcraft.studio.agent.AgentTask;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controller for agent orchestration
 * Provides API endpoints to trigger runtime agents
 */
@RestController
@RequestMapping("/api/agents")
@RequiredArgsConstructor
public class AgentController {

    private final AgentOrchestrator agentOrchestrator;

    /**
     * Execute an agent task synchronously
     */
    @PostMapping("/execute")
    public ResponseEntity<AgentResult> executeAgent(@RequestBody AgentTask task) {
        AgentResult result = agentOrchestrator.executeTask(task);
        return ResponseEntity.ok(result);
    }

    /**
     * Execute an agent task asynchronously
     */
    @PostMapping("/execute-async")
    public ResponseEntity<Long> executeAgentAsync(@RequestBody AgentTask task) {
        Long taskId = agentOrchestrator.executeTaskAsync(task);
        return ResponseEntity.ok(taskId);
    }

    /**
     * Inventory agent - check stock levels
     */
    @PostMapping("/inventory/check-stock")
    public ResponseEntity<AgentResult> checkInventoryStock() {
        AgentTask task = AgentTask.builder()
                .agentType("inventory")
                .operation("check_stock")
                .build();
        return ResponseEntity.ok(agentOrchestrator.executeTask(task));
    }

    /**
     * Order agent - calculate price for an order
     */
    @PostMapping("/order/calculate-price")
    public ResponseEntity<AgentResult> calculateOrderPrice(@RequestBody AgentTask task) {
        task.setAgentType("order");
        task.setOperation("calculate_price");
        return ResponseEntity.ok(agentOrchestrator.executeTask(task));
    }

    /**
     * Design agent - suggest fabrics for a design
     */
    @PostMapping("/design/suggest-fabrics")
    public ResponseEntity<AgentResult> suggestFabrics(@RequestBody AgentTask task) {
        task.setAgentType("design");
        task.setOperation("suggest_fabrics");
        return ResponseEntity.ok(agentOrchestrator.executeTask(task));
    }

    /**
     * Report agent - generate sales report
     */
    @PostMapping("/report/sales")
    public ResponseEntity<AgentResult> generateSalesReport() {
        AgentTask task = AgentTask.builder()
                .agentType("report")
                .operation("sales_report")
                .build();
        return ResponseEntity.ok(agentOrchestrator.executeTask(task));
    }
}

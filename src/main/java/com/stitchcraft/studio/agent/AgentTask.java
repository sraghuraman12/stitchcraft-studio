package com.stitchcraft.studio.agent;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

/**
 * Represents a task to be executed by an agent
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AgentTask {

    private String agentType; // inventory, order, design, report

    private String operation;

    private Map<String, Object> parameters;

    private String status; // pending, in_progress, completed, failed

    private Long taskId;
}

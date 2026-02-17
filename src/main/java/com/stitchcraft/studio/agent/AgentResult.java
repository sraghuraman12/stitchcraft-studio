package com.stitchcraft.studio.agent;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

/**
 * Represents the result of an agent execution
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AgentResult {

    private boolean success;

    private String message;

    private Map<String, Object> data;

    private String error;

    private Long executionTimeMs;

    public static AgentResult success(String message, Map<String, Object> data) {
        return AgentResult.builder()
                .success(true)
                .message(message)
                .data(data)
                .build();
    }

    public static AgentResult error(String message, String error) {
        return AgentResult.builder()
                .success(false)
                .message(message)
                .error(error)
                .build();
    }
}

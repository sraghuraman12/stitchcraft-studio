package com.stitchcraft.studio.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

/**
 * AgentLog entity - tracks agent execution history
 */
@Entity
@Table(name = "agent_logs")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AgentLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "agent_type", nullable = false)
    private String agentType; // inventory, order, design, report

    @Column(nullable = false)
    private String operation;

    @Column(name = "input_params", length = 5000)
    private String inputParams; // JSON

    @Column(name = "output_result", length = 5000)
    private String outputResult; // JSON

    @Column(nullable = false)
    private String status; // pending, in_progress, completed, failed

    @Column(name = "execution_time_ms")
    private Long executionTimeMs;

    @Column(name = "error_message", length = 2000)
    private String errorMessage;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "completed_at")
    private LocalDateTime completedAt;
}

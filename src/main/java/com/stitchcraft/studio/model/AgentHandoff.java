package com.stitchcraft.studio.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

/**
 * AgentHandoff entity - manages async agent workflows
 */
@Entity
@Table(name = "agent_handoffs")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AgentHandoff {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "agent_type", nullable = false)
    private String agentType;

    @Column(nullable = false)
    private String operation;

    @Column(name = "input_data", nullable = false, length = 5000)
    private String inputData; // JSON

    @Column(nullable = false)
    private String status; // pending, in_progress, completed, failed

    @Column(name = "output_data", length = 5000)
    private String outputData; // JSON

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
}

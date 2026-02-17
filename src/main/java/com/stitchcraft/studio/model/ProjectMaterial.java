package com.stitchcraft.studio.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * ProjectMaterial entity - tracks materials used in projects (many-to-many)
 */
@Entity
@Table(name = "project_materials")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProjectMaterial {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id", nullable = false)
    private Project project;

    @Column(name = "material_type", nullable = false)
    private String materialType; // fabric, thread, supply

    @Column(name = "material_id", nullable = false)
    private Long materialId;

    @Column(name = "quantity_used", nullable = false)
    private BigDecimal quantityUsed;

    @Column(nullable = false)
    private String unit;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
}

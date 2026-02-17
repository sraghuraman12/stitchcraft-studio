package com.stitchcraft.studio.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Fabric entity - represents fabric inventory
 */
@Entity
@Table(name = "fabrics")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Fabric {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String type; // cotton, fleece, vinyl, etc.

    private String color;

    private String pattern;

    @Column(name = "quantity_yards", nullable = false)
    private BigDecimal quantityYards;

    @Column(name = "cost_per_yard")
    private BigDecimal costPerYard;

    @Column(name = "purchase_date")
    private LocalDate purchaseDate;

    private String vendor;

    private String location; // which cabinet/shelf

    @Column(length = 1000)
    private String notes;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
}

package com.stitchcraft.studio.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * InventoryTransaction entity - tracks all inventory changes
 */
@Entity
@Table(name = "inventory_transactions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class InventoryTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "transaction_type", nullable = false)
    private String transactionType; // purchase, usage, adjustment

    @Column(name = "item_type", nullable = false)
    private String itemType; // fabric, thread, supply

    @Column(name = "item_id", nullable = false)
    private Long itemId;

    @Column(nullable = false)
    private BigDecimal quantity;

    private String unit;

    private BigDecimal cost;

    @Column(name = "reference_type")
    private String referenceType; // order, project, purchase

    @Column(name = "reference_id")
    private Long referenceId;

    @Column(length = 1000)
    private String notes;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
}

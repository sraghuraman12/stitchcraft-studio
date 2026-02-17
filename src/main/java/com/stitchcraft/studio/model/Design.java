package com.stitchcraft.studio.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

/**
 * Design entity - represents embroidery designs and patterns
 */
@Entity
@Table(name = "designs")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Design {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String category; // sports, holiday, custom, etc.

    @Column(name = "file_path")
    private String filePath; // path to design file

    @Column(name = "thumbnail_path")
    private String thumbnailPath;

    private String complexity; // simple, medium, complex

    @Column(name = "estimated_time_minutes")
    private Integer estimatedTimeMinutes;

    @Column(length = 1000)
    private String tags; // JSON array of tags

    @Column(length = 1000)
    private String notes;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
}

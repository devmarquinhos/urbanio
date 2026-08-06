package com.devmarquinhos.urbanio.model;

import com.devmarquinhos.urbanio.model.enums.OccurrenceCategory;
import com.devmarquinhos.urbanio.model.enums.OccurrenceStatus;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Entity
@Table(name = "occurrences")
public class Occurrence {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String protocol;

    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    private OccurrenceCategory category;

    @Enumerated(EnumType.STRING)
    private OccurrenceStatus status;

    private String address;
    private String neighborhood;
    private String city;
    private Double latitude;
    private Double longitude;

    @Column(columnDefinition = "TEXT")
    private String image; // mantem?

    @Column(name = "citizen_id", nullable = false)
    private Long citizenId;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.protocol = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.status = OccurrenceStatus.REGISTRADA;
    }
}

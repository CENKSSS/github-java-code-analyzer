package com.analiz.analizci.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "repo_metrics")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RepoMetrics {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int totalLoc;
    private int classCount;
    private int methodCount;
    private double avgMethodLength;
    private double avgComplexity;

    private int qualityScore;

    @Enumerated(EnumType.STRING)
    private QualityLevel qualityLevel;

    @OneToOne
    @JoinColumn(name = "analysis_id")
    private Analysis analysis;
}

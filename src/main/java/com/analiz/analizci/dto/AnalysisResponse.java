package com.analiz.analizci.dto;

import com.analiz.analizci.entity.Analysis;
import com.analiz.analizci.entity.QualityLevel;

public record AnalysisResponse(
        Long id,
        String repoUrl,
        Analysis.Status status,
        Integer totalLoc,
        Double avgComplexity,
        Integer qualityScore,
        QualityLevel qualityLevel
) {}

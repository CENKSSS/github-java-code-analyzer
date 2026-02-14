package com.analiz.analizci.service;

import com.analiz.analizci.dto.AnalysisResponse;
import com.analiz.analizci.entity.Analysis;
import com.analiz.analizci.repository.AnalysisRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AnalysisService {

    private final AnalysisRepository analysisRepository;
    private final AnalysisAsyncService analysisAsyncService;

    public Analysis createAnalysis(String repoUrl) {

        Analysis analysis = Analysis.builder()
                .repoUrl(repoUrl.trim())
                .status(Analysis.Status.PENDING)
                .createdAt(LocalDateTime.now())
                .build();

        analysis = analysisRepository.save(analysis);

        analysisAsyncService.runAnalysisAsync(analysis.getId());

        return analysis;
    }

    public AnalysisResponse getAnalysis(Long id) {

        Analysis analysis = analysisRepository.findById(id)
                .orElseThrow();

        var metrics = analysis.getRepoMetrics();

        // Analiz bitmemişse
        if (metrics == null) {
            return new AnalysisResponse(
                    analysis.getId(),
                    analysis.getRepoUrl(),
                    analysis.getStatus(),
                    null,
                    null,
                    null,
                    null
            );
        }

        // Analiz tamamlandıysa
        return new AnalysisResponse(
                analysis.getId(),
                analysis.getRepoUrl(),
                analysis.getStatus(),
                metrics.getTotalLoc(),
                metrics.getAvgComplexity(),
                metrics.getQualityScore(),
                metrics.getQualityLevel()
        );
    }
}

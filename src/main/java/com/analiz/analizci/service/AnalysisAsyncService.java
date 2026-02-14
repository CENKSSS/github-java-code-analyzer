package com.analiz.analizci.service;

import com.analiz.analizci.entity.Analysis;
import com.analiz.analizci.entity.RepoMetrics;
import com.analiz.analizci.entity.QualityLevel;
import com.analiz.analizci.repository.AnalysisRepository;
import com.analiz.analizci.repository.RepoMetricsRepository;
import com.analiz.analizci.service.git.GitCloneService;
import com.analiz.analizci.service.metrics.MetricsService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.nio.file.Path;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AnalysisAsyncService {

    private final AnalysisRepository analysisRepository;
    private final RepoMetricsRepository repoMetricsRepository;
    private final GitCloneService gitCloneService;
    private final MetricsService metricsService;
    private final QualityScoreService qualityScoreService;

    @Async
    public void runAnalysisAsync(Long analysisId) {

        Analysis analysis = analysisRepository.findById(analysisId).orElseThrow();

        analysis.setStatus(Analysis.Status.RUNNING);
        analysisRepository.save(analysis);

        try {
            Path path = gitCloneService.cloneRepository(analysis.getRepoUrl());

            var result = metricsService.analyze(path);

            int score;
            QualityLevel level;

            // ✅ Eğer Java method yoksa direkt 0 puan ver
            if (result.methodCount() == 0) {
                score = 0;
                level = QualityLevel.JUNIOR;
            } else {
                score = qualityScoreService.calculateScore(
                        result.avgMethodLength(),
                        result.avgComplexity()
                );
                level = qualityScoreService.determineLevel(score);
            }

            RepoMetrics metrics = RepoMetrics.builder()
                    .totalLoc(result.totalLoc())
                    .classCount(result.classCount())
                    .methodCount(result.methodCount())
                    .avgMethodLength(result.avgMethodLength())
                    .avgComplexity(result.avgComplexity())
                    .qualityScore(score)
                    .qualityLevel(level)
                    .analysis(analysis)
                    .build();

            repoMetricsRepository.save(metrics);

            analysis.setStatus(Analysis.Status.COMPLETED);
            analysis.setCompletedAt(LocalDateTime.now());

        } catch (Exception e) {
            e.printStackTrace();
            analysis.setStatus(Analysis.Status.FAILED);
        }

        analysisRepository.save(analysis);
    }
}

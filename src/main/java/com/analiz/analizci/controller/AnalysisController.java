package com.analiz.analizci.controller;

import com.analiz.analizci.dto.AnalysisResponse;
import com.analiz.analizci.entity.Analysis;
import com.analiz.analizci.service.AnalysisService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/analysis")
@RequiredArgsConstructor
public class AnalysisController {

    private final AnalysisService analysisService;

    @PostMapping
    public Analysis create(@RequestBody String repoUrl) {
        return analysisService.createAnalysis(repoUrl);
    }

    @GetMapping("/{id}")
    public AnalysisResponse getAnalysis(@PathVariable Long id) {
        return analysisService.getAnalysis(id);
    }
}

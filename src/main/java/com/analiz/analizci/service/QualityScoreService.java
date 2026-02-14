package com.analiz.analizci.service;

import com.analiz.analizci.entity.QualityLevel;
import org.springframework.stereotype.Service;

@Service
public class QualityScoreService {

    public int calculateScore(double avgMethodLength, double avgComplexity) {

        int score = 100;

        // Method Length penalty
        if (avgMethodLength > 50) score -= 30;
        else if (avgMethodLength > 30) score -= 15;

        // Complexity penalty
        if (avgComplexity > 20) score -= 50;
        else if (avgComplexity > 10) score -= 30;
        else if (avgComplexity > 5) score -= 15;

        if (score < 0) score = 0;

        return score;
    }

    public QualityLevel determineLevel(int score) {

        if (score >= 85) return QualityLevel.SENIOR;
        if (score >= 65) return QualityLevel.MID;
        return QualityLevel.JUNIOR;
    }
}

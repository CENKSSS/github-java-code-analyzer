package com.analiz.analizci.service.metrics;

import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.body.ClassOrInterfaceDeclaration;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.ast.stmt.*;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class MetricsService {

    public MetricsResult analyze(Path projectPath) {

        AtomicInteger totalLoc = new AtomicInteger();
        AtomicInteger classCount = new AtomicInteger();
        AtomicInteger methodCount = new AtomicInteger();
        AtomicInteger totalMethodLines = new AtomicInteger();
        AtomicInteger totalComplexity = new AtomicInteger();

        try {
            Files.walk(projectPath)
                    .filter(p -> p.toString().endsWith(".java"))
                    .forEach(p -> {

                        try {
                            var compilationUnit = StaticJavaParser.parse(p);

                            totalLoc.addAndGet(Files.readAllLines(p).size());

                            compilationUnit.findAll(ClassOrInterfaceDeclaration.class)
                                    .forEach(c -> classCount.incrementAndGet());

                            compilationUnit.findAll(MethodDeclaration.class)
                                    .forEach(m -> {

                                        methodCount.incrementAndGet();

                                        int complexity = 1;

                                        complexity += m.findAll(IfStmt.class).size();
                                        complexity += m.findAll(ForStmt.class).size();
                                        complexity += m.findAll(WhileStmt.class).size();
                                        complexity += m.findAll(DoStmt.class).size();
                                        complexity += m.findAll(SwitchEntry.class).size();
                                        complexity += m.findAll(CatchClause.class).size();

                                        totalComplexity.addAndGet(complexity);

                                        if (m.getBegin().isPresent() && m.getEnd().isPresent()) {
                                            int lines =
                                                    m.getEnd().get().line - m.getBegin().get().line + 1;
                                            totalMethodLines.addAndGet(lines);
                                        }
                                    });

                        } catch (Exception ignored) {}
                    });

        } catch (IOException e) {
            throw new RuntimeException("Analysis failed");
        }

        double avgMethodLength =
                methodCount.get() == 0 ? 0 :
                        (double) totalMethodLines.get() / methodCount.get();

        double avgComplexity =
                methodCount.get() == 0 ? 0 :
                        (double) totalComplexity.get() / methodCount.get();

        return new MetricsResult(
                totalLoc.get(),
                classCount.get(),
                methodCount.get(),
                avgMethodLength,
                avgComplexity
        );
    }

    public record MetricsResult(
            int totalLoc,
            int classCount,
            int methodCount,
            double avgMethodLength,
            double avgComplexity
    ) {}
}

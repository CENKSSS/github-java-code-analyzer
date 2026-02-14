                                                                                                                      GitHub Java Code Analyzer

(English)Project Overview

This project is a lightweight static code analysis service built with Spring Boot.
It analyzes public GitHub repositories by cloning them locally, scanning Java source files, calculating cyclomatic complexity, and generating a rule-based quality score.

The analysis process runs asynchronously and persists results in PostgreSQL.
The system exposes REST endpoints to trigger repository analysis and retrieve computed metrics.

The primary objective of this project is to demonstrate backend architecture design, asynchronous workflow management, static code analysis fundamentals, and heuristic-based metric evaluation.

This is not intended to be a full production-grade static analysis engine.
The quality classification is derived from a simplified heuristic scoring model.

How It Works

A client submits a repository URL to the API.

The repository is cloned to the local file system.

Java source files are scanned and parsed.

Cyclomatic complexity and method-level statistics are computed.

A quality score is calculated based on predefined heuristic rules.

The results are stored in PostgreSQL.

The client retrieves the analysis outcome via a GET endpoint.

If no Java methods are detected, the repository is assigned a score of 0 and classified as JUNIOR level.

Example Analysis Result

The following example shows the analysis result of a large production-level framework:

Repository:
https://github.com/spring-projects/spring-framework

Retrieved via:

GET /api/analysis/18

Example response:

{
"id": 18,
"repoUrl": "https://github.com/spring-projects/spring-framework",
"status": "COMPLETED",
"totalLoc": 1033688,
"avgComplexity": 1.2379407017245774,
"qualityScore": 100,
"qualityLevel": "SENIOR"
}


This result indicates:

Over one million lines of Java code were processed.

The average cyclomatic complexity across analyzed methods is relatively low.

According to the current heuristic scoring rules, the repository is classified as SENIOR level.

The classification reflects the defined scoring logic and does not represent a comprehensive industrial-grade quality assessment.

-----------------------------

(Türkçe)Proje Özeti

Bu proje, Spring Boot ile geliştirilmiş hafif bir statik kod analiz servisidir.
Public GitHub repolarını yerel olarak klonlar, Java kaynak dosyalarını tarar, cyclomatic complexity hesaplar ve kural tabanlı bir kalite skoru üretir.

Analiz süreci asenkron olarak çalışır ve sonuçlar PostgreSQL veritabanında saklanır.
Sistem, repository analizini başlatmak ve hesaplanan metrikleri almak için REST endpoint’leri sunar.

Bu projenin temel amacı; backend mimarisi tasarımını, asenkron iş akışı yönetimini, statik kod analizi temellerini ve heuristik tabanlı metrik değerlendirmesini göstermektir.

Bu proje production seviyesinde tam kapsamlı bir statik analiz motoru değildir.
Kalite sınıflandırması, basitleştirilmiş bir heuristik skorlama modeline dayanmaktadır.

Nasıl Çalışır?

İstemci, API’ye bir repository URL’i gönderir.

Repository yerel dosya sistemine klonlanır.

Java kaynak dosyaları taranır ve parse edilir.

Cyclomatic complexity ve method seviyesinde istatistikler hesaplanır.

Önceden tanımlanmış heuristik kurallara göre bir kalite skoru üretilir.

Sonuçlar PostgreSQL veritabanına kaydedilir.

İstemci, analiz sonucunu GET endpoint’i üzerinden alır.

Eğer herhangi bir Java method tespit edilmezse, repository 0 puan alır ve JUNIOR seviyesinde sınıflandırılır.

Örnek Analiz Sonucu

Aşağıdaki örnek, production seviyesinde büyük bir framework için yapılan analiz sonucunu göstermektedir:

Repository:
https://github.com/spring-projects/spring-framework

Şu endpoint üzerinden alınmıştır:

GET /api/analysis/18

Örnek çıktı:

{
"id": 18,
"repoUrl": "https://github.com/spring-projects/spring-framework",
"status": "COMPLETED",
"totalLoc": 1033688,
"avgComplexity": 1.2379407017245774,
"qualityScore": 100,
"qualityLevel": "SENIOR"
}


Bu sonuç şunu göstermektedir:

Bir milyondan fazla satır Java kodu işlenmiştir.

Analiz edilen methodlar genelinde ortalama cyclomatic complexity değeri görece düşüktür.

Tanımlanan heuristik skorlama kurallarına göre repository SENIOR seviyesinde sınıflandırılmıştır.

Bu sınıflandırma, tanımlanmış skorlama mantığını yansıtır ve kapsamlı, endüstriyel seviyede bir kalite değerlendirmesi anlamına gelmez.

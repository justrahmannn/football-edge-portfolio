# Football Edge Analyzer — Engineering Portfolio

**Rahman Aghazada | Computer Science student | AI-assisted backend development**

A personal football analytics project designed to automate match-data ingestion, organize historical statistics and support reproducible statistical analysis. This repository is a public technical case study of an application under active development.

## Motivation

I wanted to combine my interest in football with backend engineering and learn how to transform raw datasets into structured information. Key challenges include data consistency, repeatable ingestion and preventing information leakage in time-dependent analysis.

## Technology stack

| Area | Technology |
| --- | --- |
| Backend | Java 21, Spring Boot 3.4.3 |
| Persistence | Spring Data JPA, Hibernate, PostgreSQL |
| Schema management | Flyway |
| Data ingestion | Apache Commons CSV |
| Testing | Spring Boot Test, H2, Mockito |
| Build | Maven |
| Development workflow | GitHub, AI coding agents |

## High-level architecture

```mermaid
flowchart LR
    A[Historical CSV data] --> B[Parsing and ingestion]
    B --> C[Domain entities and persistence]
    C --> D[(PostgreSQL)]
    D --> E[Statistical analysis layer]
    E --> F[Analysis outputs]
```

This diagram represents the intended data flow, including analysis components under development.

## Engineering decisions

- Model leagues, seasons, teams, fixtures and fixture statistics as separate domain concepts.
- Manage schema evolution through Flyway migrations.
- Separate historical training and backtesting data from current-season form calculations.
- Prevent future match results from entering earlier statistical windows.
- Use an H2 test profile to support verification without a running PostgreSQL instance.

## Documented progress

The internal project state document records historical data ingestion across ten leagues, including 15,121 matches and 264 teams at that checkpoint. It also records a successful Maven test and package run. These are documented development milestones, not independently reproduced benchmarks for this public portfolio.

## AI-assisted development

I use AI coding agents to help break down engineering tasks, propose implementations and troubleshoot issues. The workflow emphasizes Git-based changes, automated tests and verification before accepting changes. AI assistance is part of the development process, rather than a claim that every implementation was written manually.

## Next steps

- Continue feature engineering and statistical aggregation.
- Evaluate models using time-aware backtesting.
- Improve reproducibility and data-quality checks.

## Repository scope

The original application remains private. This portfolio contains a high-level technical overview only; it does not include private source code, credentials, datasets or deployment configuration. It is not a runnable release.

[LinkedIn](https://www.linkedin.com/in/rhman-aghazad/)

# Football Edge Analyzer — Engineering Portfolio

**Rahman Aghazada | Computer Science student | AI-assisted backend development**

A personal football analytics project designed to automate match-data ingestion, organize historical statistics and support reproducible statistical analysis. **This repository is a simplified public demo of the original Football Edge Analyzer. The main application remains private. This separate demo was created to showcase backend engineering, architecture, tests and AI-assisted development without exposing private implementation.**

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

The original application remains private. This demo contains newly written illustrative code and synthetic fixtures, not copied private source, credentials or real datasets. The original project uses PostgreSQL; this demo uses in-memory H2 and Flyway for easy local setup. The demo does not implement the full ingestion or prediction pipeline.

[LinkedIn](https://www.linkedin.com/in/rhman-aghazad/)

## Run the public demo

Requires Java 21 and Maven 3.9+.

```bash
mvn verify
mvn spring-boot:run
```

Open http://localhost:8080 for the demo interface.

| Endpoint | Purpose |
| --- | --- |
| GET /api/demo/fixtures | List three synthetic fixtures |
| GET /api/demo/summary?before=2026-01-03 | Summarize matches strictly before the cutoff |

Expected sample response: `{"matches":2,"averageGoals":1.5,"bothTeamsScored":1}`.

The demo includes controller, service, JPA repository, Flyway migration, unit tests and HTTP integration tests. See [AI workflow](docs/AI-WORKFLOW.md) and the Actions tab for CI status. The public demo code was prepared with AI assistance; its test results should be checked before presenting it as verified.

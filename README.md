# Client Onboarding and Legacy Data Migration

![Build](https://github.com/Munmit/Learn_OOP_Java/actions/workflows/build.yml/badge.svg)

A small REST service that onboards clients and migrates a messy legacy CSV into a database. Built over 3 days to sharpen Java, SQL, APIs, testing and delivery skills, with the BA artefacts kept next to the code.

## 3-day progress tracker

### Day 1: Code, bugs and edge cases
- [ ] Finish `Client` invariants, `Individual`, `Corporate` (tests first)
- [ ] Add 3+ validation rules (Strategy pattern) with tests
- [ ] Bug hunt 01-05 attempted and logged in `docs/bug-hunt-log.md`
- [ ] `docs/edge-cases.md` started

### Day 2: APIs, SQL and migration
- [ ] `POST /clients`, `GET /clients/{id}` with correct status codes (201, 400, 404, 409)
- [ ] CSV migration with rejects report and reconciliation (loaded + rejected = source)
- [ ] SQL practice: duplicates, reconciliation, joins, GROUP BY/HAVING
- [ ] Bug hunt 06-10 attempted and logged

### Day 3: Architecture, cloud, CI/CD and delivery
- [ ] Architecture diagram in `docs/architecture.md`; can explain the data flow aloud
- [ ] 5-6 user stories with Given/When/Then, test plan, deployment checklist
- [ ] Cloud and CI/CD talking points in `docs/interview-prep.md`
- [ ] 5-minute mock interview done

## Run it
```bash
mvn verify                 # build + tests
mvn spring-boot:run        # start the API, then GET http://localhost:8080/api/ping
```
H2 console: http://localhost:8080/h2-console (JDBC URL `jdbc:h2:mem:onboarding`, user `sa`).

## Layout
```
src/main/java/onboarding/   domain/ validation/ api/ migration/
src/test/java/              JUnit 5 tests
data/legacy_clients.csv     messy sample input for the migration
bug-hunt/                   planted-bug snippets (answers/ is a spoiler)
docs/                       BA artefacts and interview prep
```

## Workflow
Commit after each exercise. Open a PR per day and review it yourself. Tag at the end of each day (`git tag day-1-complete`). CI runs `mvn verify` on every push.

## Learning log
**Day 1:** what I learned / what confused me

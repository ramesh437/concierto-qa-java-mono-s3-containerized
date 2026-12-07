# concierto-qa-java-mono-s3-containerized

Golden QA app for **MOD-8032 Scenario S3** — **block M-Container-Mono at Recommendation**:

| Check | Expected |
|-------|----------|
| Single Maven module | One `pom.xml` at repo root |
| `isContainerized` | **`true`** (`Dockerfile` + `docker-compose.yml`) |
| Software portability blockers | **0** (plain Java SE — no Spring) |
| M-Container-Mono | **Blocked** with container-artifacts message |
| Studio | Do not enter pathway |

Unlike [docker/awesome-compose/spring-postgres](https://github.com/docker/awesome-compose/tree/master/spring-postgres), this is **one app / one service** (no separate DB service module tree).

**Size:** ~**12,000+** lines of Java (generated domain + analytics services for realistic scan volume). Regenerate with `python tools/generate_loc.py`.

## Local run

```bash
mvn -q package
java -jar target/java-mono-s3-containerized-1.0.0-SNAPSHOT.jar
```

## Docker

```bash
docker compose up --build
```

## Concierto onboarding

Upload zip or push to GitHub and onboard. Confirm `tech-stack.json` has `containerization.isContainerized: true`.
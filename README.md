# URL shortener: built step by step

System design practice: we build the design from the whiteboard, one increment at a time,
and each step teaches one interview topic.

## Run it

Open this folder in IntelliJ (File > Open > select `pom.xml` > Open as Project), JDK 21.

- Run `UrlShortenerApplication`
- Create:   `POST http://localhost:8080/api/urls`  body `{"longUrl": "https://leetcode.com"}`
- Redirect: open the returned `shortUrl` in a browser
- Database: `http://localhost:8080/h2-console` (JDBC URL `jdbc:h2:mem:shortener`, user `sa`, no password)

## Roadmap

| Step | What we add | Interview topic |
| --- | --- | --- |
| 1 | **Base62 encoder** (you write it; `Base62Test` checks it) | Code generation, why 7 characters is enough |
| 2 | Error handling, 302 vs 301, custom aliases | API design |
| 3 | Redis cache-aside on the redirect path | Caching, hit rate, TTL, eviction |
| 4 | Two instances behind an nginx load balancer: watch the counter break, then fix it | Unique IDs across servers (DB sequence, Redis INCR, ID ranges) |
| 5 | Bloom filter: skip the database for codes that don't exist | Probabilistic data structures |
| 6 | Rate limiting on create | Abuse protection, token bucket |
| 7 | Click analytics through a queue | Async processing, eventual consistency |
| 8 | Load test with k6 | Measuring before and after |

## Status

- [x] v1 scaffold: create + redirect, H2 database, in-memory counter
- [ ] Step 1: Base62.encode

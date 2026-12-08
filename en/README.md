# Java One

<p align="center">
  <a href="../README.md"><img src="https://img.shields.io/badge/PT-Português-6b7280?style=for-the-badge" alt="Português"></a>
  &nbsp;
  <a href="README.md"><img src="https://img.shields.io/badge/EN-English-1D4ED8?style=for-the-badge" alt="English"></a>
</p>

<p align="center">
  <a href="https://www.pensarbem.com.br/java-one-en"><img src="../docs/covers/java-one-en.png" alt="Java One cover" width="180"></a>
  <a href="https://www.pensarbem.com.br/java-one-v2"><img src="../docs/covers/java-one-v2-en.png" alt="Java One volume 2 cover" width="180"></a>
</p>


Aurora Commerce needs a catalog another company can call. Volume 1 teaches Java by building that API: from the first `println` to JWT, through Spring Boot, JPA, validation and tests. Volume 2 takes the same live API and deals with what CRUD never taught — the query that hurts, cache, queue, load, the OpenTelemetry trail.

<p align="center">
  [![Preview](https://img.shields.io/badge/Pensar_Bem-preview-009739?style=for-the-badge)](https://www.pensarbem.com.br/java-one-en)
  [![Amazon](https://img.shields.io/badge/Amazon-buy-FF9900?style=for-the-badge)](https://www.amazon.com.br/dp/B0HK8KY66C)
</p>
<p align="center">
  [![Preview](https://img.shields.io/badge/Pensar_Bem-preview-009739?style=for-the-badge)](https://www.pensarbem.com.br/java-one-v2)
  [![Amazon](https://img.shields.io/badge/Amazon-buy-FF9900?style=for-the-badge)](https://www.amazon.com.br/dp/B0HRVFBHTW)
</p>

## The system the two volumes build

```mermaid
flowchart TB
  subgraph v1 [Volume 1 · Aurora Comércio]
    HTTP[HTTP JSON] --> CTL[Controller]
    CTL --> SVC[Service]
    SVC --> REPO[Repository]
    CTL --> JWT[JWT / Spring Security]
    REPO --> PG[(PostgreSQL)]
  end
  subgraph v2 [Volume 2 · produção]
    API[API do volume 1] --> CACHE[Cache]
    API --> FILA[Fila]
    API --> OTEL[OpenTelemetry]
    OTEL --> PROM[Prometheus]
    CI[CI] --> K6[k6 · carga]
  end
  v1 --> v2
```


## How to follow the book

The e-book teaches; this folder lets the program run. Open `pt/v1`, build the image and start a shell. Each chapter has an examples folder — the file **as it stood at that point in the story**, not the finished system.

```bash
cd pt/v1
docker build -t book .
docker run --rm -it -v "${PWD}:/projeto" book bash
```

In PowerShell the volume is `"${PWD}:/projeto"`. The final project, when present, is the whole system at the last chapter — useful once you have built the pieces.


Volume 2 lives in [`pt/v2/`](../pt/v2/).

## How this book connects

- **[Java One · volume 2](../pt/v2/)** — the same API, now with cache, queue, load and what the night shift sees
- **[SQL One](../../sql-one/en/README.md)** — the SQL JPA writes — and what happens when the query hurts
- **[Docker One](../../docker-one/en/README.md)** — the image that takes the API off the chapter's machine
- **[CI/CD One](../../cicd-one/en/README.md)** — the pipeline volume 2 assumes once the API has tests
- **[Linux One](../../linux-one/en/README.md)** — the shell where `mvn` and `docker` actually run

## License

Companion code is MIT (Thiago Nogueira / Editora Pensar Bem). Book text, covers and art belong to the publisher.

— [Editora Pensar Bem](https://www.pensarbem.com.br) · [technology catalog](https://www.pensarbem.com.br/tecnologia)

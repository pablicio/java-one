# Java One — companion source code

<p align="center">
  <a href="../README.md"><img src="https://img.shields.io/badge/PT-Português-6b7280?style=for-the-badge" alt="Português"></a>
  &nbsp;
  <a href="README.md"><img src="https://img.shields.io/badge/EN-English-1D4ED8?style=for-the-badge" alt="English"></a>
</p>


<p align="center">
  <a href="https://www.pensarbem.com.br/java-one-en"><img src="../docs/covers/java-one-en.png" alt="Cover Java One From the first println to a REST API in production" width="180"></a>
  <a href="https://www.pensarbem.com.br/java-one-v2"><img src="../docs/covers/java-one-v2-en.png" alt="Cover Java One Volume 2 · Engineering in Production" width="180"></a>
</p>

**From the first println to a REST API in production — then the engineering that survives the night shift.**

Official examples, Docker images and final projects for the **Java One** series from [Editora Pensar Bem](https://www.pensarbem.com.br/tecnologia). The e-book is not in this repository. What you get here is the code the book builds, chapter by chapter, so you can run it, break it and fix it.

<p align="center">
  [![Preview and buy](https://img.shields.io/badge/Pensar_Bem-preview-009739?style=for-the-badge)](https://www.pensarbem.com.br/java-one-en)
  [![Amazon](https://img.shields.io/badge/Amazon-buy-FF9900?style=for-the-badge)](https://www.amazon.com.br/dp/B0HK8KY66C)
  [![Portuguese edition](https://img.shields.io/badge/Edição-português-009739?style=for-the-badge)](https://www.pensarbem.com.br/java-one)
</p>
<p align="center">
  [![Preview and buy](https://img.shields.io/badge/Pensar_Bem-preview-009739?style=for-the-badge)](https://www.pensarbem.com.br/java-one-v2)
  [![Amazon](https://img.shields.io/badge/Amazon-buy-FF9900?style=for-the-badge)](https://www.amazon.com.br/dp/B0HRVFBHTW)
  [![Portuguese edition](https://img.shields.io/badge/Edição-português-009739?style=for-the-badge)](https://www.pensarbem.com.br/java-one-v2)
</p>

## Why this repository exists

Every Pensar Bem programming book teaches by building a real system. This repository is the lab bench: one folder per chapter, the file as it stood at that point in the story, a Dockerfile with pinned versions, and a final project when the volume ships a full system.

Search terms this archive is built to answer: source code Java Spring Boot REST API JPA PostgreSQL JWT tests Docker.

## Volumes in this repository

| Book | Folder | Page |
|---|---|---|
| Java One · From the first println to a REST API in production | [../pt/v1/](../pt/v1/) | [https://www.pensarbem.com.br/java-one](https://www.pensarbem.com.br/java-one) |
| Java One · Volume 2 · Engineering in Production | [../pt/v2/](../pt/v2/) | [https://www.pensarbem.com.br/java-one-v2](https://www.pensarbem.com.br/java-one-v2) |

## How to run it

1. Clone this repository.
2. Open the volume folder. English trees live under `en/v1` when the English edition has its own filenames; otherwise use `pt/v1` (chapter slugs match the Portuguese edition, which the English book also uses).
3. Follow that folder's README for the Docker command.

```bash
git clone <this-repo-url> java-one
cd java-one/pt/v1
```

In PowerShell the Docker volume is `"${PWD}:/projeto"`.

## The book, not the zip

PDF and EPUB — story, commented failures and a free preview — live at [pensarbem.com.br/tecnologia](https://www.pensarbem.com.br/tecnologia). If a file appears in more than one chapter, each chapter folder keeps the version from that point in the book.

### Java One — From the first println to a REST API in production

Java from scratch to a complete REST API: Spring Boot, PostgreSQL, JPA, validation, JWT, tests and Docker. A single project grows chapter by chapter — no loose examples, no theory before it is needed.

Code: `pt/v1/` (Portuguese filenames, same programs). Book: [https://www.pensarbem.com.br/java-one](https://www.pensarbem.com.br/java-one).
### Java One — Volume 2 · Engineering in Production

Northstar Market's API leaves CRUD behind and enters real production: module boundaries, the order domain, a query that hurts, cache, a queue, consistency, OAuth2, load tests, observability and the moment to extract a service. The second volume of Java One — this is no longer Spring Boot; it is the decision behind a system that is already live.

Code: `pt/v2/` (Portuguese filenames, same programs). Book: [https://www.pensarbem.com.br/java-one-v2](https://www.pensarbem.com.br/java-one-v2).


## Languages

- **Português:** [../README.md](../README.md) and code under `pt/`.
- **English:** this page. English-named sources, when they exist, live under `en/`.

## License

Companion code is MIT (Thiago Nogueira / Editora Pensar Bem). Book text, covers and art belong to the publisher and are not in this repository.

— [Editora Pensar Bem](https://www.pensarbem.com.br) · [technology catalog](https://www.pensarbem.com.br/tecnologia)

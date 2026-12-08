# Java One · volume 2

<p align="center">
  <a href="../../README.md"><img src="https://img.shields.io/badge/PT-Português-009739?style=for-the-badge" alt="Português"></a>
  &nbsp;
  <a href="../../en/README.md"><img src="https://img.shields.io/badge/EN-English-6b7280?style=for-the-badge" alt="English"></a>
</p>


<p align="center">
  <a href="../v1/"><img src="https://img.shields.io/badge/v1-API-6b7280?style=for-the-badge" alt="Volume 1 · API Spring Boot"></a>
  <a href="../v2/"><img src="https://img.shields.io/badge/v2-Producao-009739?style=for-the-badge" alt="Volume 2 · Produção"></a>
</p>
<p align="center">
  <a href="https://www.pensarbem.com.br/java-one-v2"><img src="../../docs/covers/java-one-v2.png" alt="Capa Java One volume 2" width="220"></a>
</p>

<p align="center">
  <a href="https://www.pensarbem.com.br/java-one-v2"><img src="https://img.shields.io/badge/Prévia-Pensar_Bem-009739?style=for-the-badge" alt="Prévia e compra"></a>
  <a href="https://www.amazon.com.br/dp/B0HRVFBHTW"><img src="https://img.shields.io/badge/Amazon-comprar-FF9900?style=for-the-badge" alt="Amazon"></a>
</p>

A API do volume 1 está no ar. Agora a consulta dói, o cache mente, a fila enche e alguém pede o rastilho do pedido das 3h. Este volume é engenharia em produção: limites de módulo, carga com k6, OpenTelemetry, Prometheus, o CI.

```mermaid
flowchart LR
  API[API] --> CACHE[Cache]
  API --> FILA[Fila]
  API --> OTEL[OpenTelemetry]
  OTEL --> PROM[Prometheus]
  CI[CI] --> K6[k6]
```


## Rodar

O livro está em pensarbem.com.br. Aqui é o laboratório: o código da página, na ordem dos capítulos. Nesta pasta, monte a imagem e abra um terminal.

```bash
cd .
docker build -t livro .
docker run --rm -it -v "${PWD}:/projeto" livro bash
```

No PowerShell o volume fica `"${PWD}:/projeto"`. Quando tem `projeto-final/` (ou `projeto/`), é o sistema no último capítulo.


## Com quem este livro conversa

- **[Volume 1](../v1/)** — a API que este volume opera
- **[CI/CD One](../../../cicd-one/)** — o pipeline por trás do CI desta pasta
- **[Docker One](../../../docker-one/)** — o que a imagem de produção precisa ter

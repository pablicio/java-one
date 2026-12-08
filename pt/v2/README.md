# Java One · volume 2

<p align="center">
  <a href="../../README.md"><img src="https://img.shields.io/badge/PT-Português-009739?style=for-the-badge" alt="Português"></a>
  &nbsp;
  <a href="../../en/README.md"><img src="https://img.shields.io/badge/EN-English-6b7280?style=for-the-badge" alt="English"></a>
</p>

<p align="center">
  <a href="https://www.pensarbem.com.br/java-one-v2"><img src="../../docs/covers/java-one-v2.png" alt="Capa Java One volume 2" width="220"></a>
</p>

<p align="center">
  [![Prévia e compra](https://img.shields.io/badge/Pensar_Bem-prévia_e_compra-009739?style=for-the-badge)](https://www.pensarbem.com.br/java-one-v2)
  [![Amazon](https://img.shields.io/badge/Amazon-comprar-FF9900?style=for-the-badge)](https://www.amazon.com.br/dp/B0HRVFBHTW)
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


## Como acompanhar o livro

O e-book ensina; esta pasta deixa o programa rodando. Entre em `.`, construa a imagem e abra um terminal nela. Cada capítulo do livro tem uma pasta de exemplos — a versão do arquivo **naquele ponto da história**, não a versão final.

```bash
cd .
docker build -t livro .
docker run --rm -it -v "${PWD}:/projeto" livro bash
```

No PowerShell o volume é `"${PWD}:/projeto"`. O projeto final, quando existe, é o sistema inteiro no estado do último capítulo — útil para ver o desenho completo depois de ter construído as peças.


## Com quem este livro conversa

- **[Volume 1](../v1/)** — a API que este volume opera
- **[CI/CD One](../../../cicd-one/)** — o pipeline por trás do CI desta pasta
- **[Docker One](../../../docker-one/)** — o que a imagem de produção precisa ter

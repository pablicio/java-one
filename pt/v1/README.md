# Java One · volume 1

<p align="center">
  <a href="../../README.md"><img src="https://img.shields.io/badge/PT-Português-009739?style=for-the-badge" alt="Português"></a>
  &nbsp;
  <a href="../../en/README.md"><img src="https://img.shields.io/badge/EN-English-6b7280?style=for-the-badge" alt="English"></a>
</p>


<p align="center">
  <a href="../v1/"><img src="https://img.shields.io/badge/v1-API-009739?style=for-the-badge" alt="Volume 1 · API Spring Boot"></a>
  <a href="../v2/"><img src="https://img.shields.io/badge/v2-Producao-6b7280?style=for-the-badge" alt="Volume 2 · Produção"></a>
</p>
<p align="center">
  <a href="https://www.pensarbem.com.br/java-one"><img src="../../docs/covers/java-one.png" alt="Capa Java One" width="220"></a>
</p>

<p align="center">
  <a href="https://www.pensarbem.com.br/java-one"><img src="https://img.shields.io/badge/Prévia-Pensar_Bem-009739?style=for-the-badge" alt="Prévia e compra"></a>
  <a href="https://www.amazon.com.br/dp/B0HK8KY66C"><img src="https://img.shields.io/badge/Amazon-comprar-FF9900?style=for-the-badge" alt="Amazon"></a>
  <a href="https://www.pensarbem.com.br/java-one-en"><img src="https://img.shields.io/badge/English-edition-1D4ED8?style=for-the-badge" alt="English edition"></a>
</p>

Você escreve Java antes de entender Java. A loja ganha um catálogo: entidade, repositório, serviço, controller, DTO, validação, JWT, teste e a imagem Docker. Cada pasta em `capitulos/` é o programa **daquele** capítulo; `projeto-final/` é a API inteira no último estado.

```mermaid
flowchart LR
  CLI[Cliente HTTP] --> CTL[Controller]
  CTL --> SVC[Service]
  SVC --> REPO[Repository / JPA]
  REPO --> DB[(PostgreSQL)]
  CTL --> SEC[JWT]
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

- **[Volume 2](../v2/)** — produção: cache, fila, carga, observabilidade
- **[SQL One](../../../sql-one/)** — o SQL por trás do JPA
- **[Docker One](../../../docker-one/)** — a imagem desta pasta

# Java One · volume 1

<p align="center">
  <a href="../../README.md"><img src="https://img.shields.io/badge/PT-Português-009739?style=for-the-badge" alt="Português"></a>
  &nbsp;
  <a href="../../en/README.md"><img src="https://img.shields.io/badge/EN-English-6b7280?style=for-the-badge" alt="English"></a>
</p>

<p align="center">
  <a href="https://www.pensarbem.com.br/java-one"><img src="../../docs/covers/java-one.png" alt="Capa Java One" width="220"></a>
</p>

<p align="center">
  [![Prévia e compra](https://img.shields.io/badge/Pensar_Bem-prévia_e_compra-009739?style=for-the-badge)](https://www.pensarbem.com.br/java-one)
  [![Amazon](https://img.shields.io/badge/Amazon-comprar-FF9900?style=for-the-badge)](https://www.amazon.com.br/dp/B0HK8KY66C)
  [![English edition](https://img.shields.io/badge/English-edition-1D4ED8?style=for-the-badge)](https://www.pensarbem.com.br/java-one-en)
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


## Como acompanhar o livro

O e-book ensina; esta pasta deixa o programa rodando. Entre em `.`, construa a imagem e abra um terminal nela. Cada capítulo do livro tem uma pasta de exemplos — a versão do arquivo **naquele ponto da história**, não a versão final.

```bash
cd .
docker build -t livro .
docker run --rm -it -v "${PWD}:/projeto" livro bash
```

No PowerShell o volume é `"${PWD}:/projeto"`. O projeto final, quando existe, é o sistema inteiro no estado do último capítulo — útil para ver o desenho completo depois de ter construído as peças.


## Com quem este livro conversa

- **[Volume 2](../v2/)** — produção: cache, fila, carga, observabilidade
- **[SQL One](../../../sql-one/)** — o SQL por trás do JPA
- **[Docker One](../../../docker-one/)** — a imagem desta pasta

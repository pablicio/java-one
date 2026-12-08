# Java One

<p align="center">
  <a href="README.md"><img src="https://img.shields.io/badge/PT-Português-009739?style=for-the-badge" alt="Português"></a>
  &nbsp;
  <a href="en/README.md"><img src="https://img.shields.io/badge/EN-English-6b7280?style=for-the-badge" alt="English"></a>
</p>

<p align="center">
  <a href="https://www.pensarbem.com.br/java-one"><img src="docs/covers/java-one.png" alt="Capa Java One" width="180"></a>
  <a href="https://www.pensarbem.com.br/java-one-v2"><img src="docs/covers/java-one-v2.png" alt="Capa Java One volume 2" width="180"></a>
</p>


A Aurora Comércio precisa de um catálogo que outra empresa consiga chamar. O volume 1 ensina Java construindo essa API: do primeiro `println` ao JWT, passando por Spring Boot, JPA, validação e teste. O volume 2 pega a mesma API no ar e trata o que o CRUD não ensina — consulta que dói, cache, fila, carga, o rastilho do OpenTelemetry.

<p align="center">
  [![Prévia e compra](https://img.shields.io/badge/Pensar_Bem-prévia_e_compra-009739?style=for-the-badge)](https://www.pensarbem.com.br/java-one)
  [![Amazon](https://img.shields.io/badge/Amazon-comprar-FF9900?style=for-the-badge)](https://www.amazon.com.br/dp/B0HK8KY66C)
  [![English edition](https://img.shields.io/badge/English-edition-1D4ED8?style=for-the-badge)](https://www.pensarbem.com.br/java-one-en)
</p>
<p align="center">
  [![Prévia e compra](https://img.shields.io/badge/Pensar_Bem-prévia_e_compra-009739?style=for-the-badge)](https://www.pensarbem.com.br/java-one-v2)
  [![Amazon](https://img.shields.io/badge/Amazon-comprar-FF9900?style=for-the-badge)](https://www.amazon.com.br/dp/B0HRVFBHTW)
</p>

## O sistema que os dois volumes constroem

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


No volume 1 cada camada aparece quando o projeto precisa dela: primeiro o programa roda, depois o objeto, depois o banco, depois a rota, depois o token. Nada de XML mágico no capítulo 2. No volume 2 a API já existe; o problema é ela continuar existindo na sexta à noite.

## Como acompanhar o livro

O e-book ensina; esta pasta deixa o programa rodando. Entre em `pt/v1`, construa a imagem e abra um terminal nela. Cada capítulo do livro tem uma pasta de exemplos — a versão do arquivo **naquele ponto da história**, não a versão final.

```bash
cd pt/v1
docker build -t livro .
docker run --rm -it -v "${PWD}:/projeto" livro bash
```

No PowerShell o volume é `"${PWD}:/projeto"`. O projeto final, quando existe, é o sistema inteiro no estado do último capítulo — útil para ver o desenho completo depois de ter construído as peças.


O volume 2 vive em [`pt/v2/`](pt/v2/).

## Com quem este livro conversa

- **[Java One · volume 2](pt/v2/)** — a mesma API, agora com cache, fila, carga e o que o plantão vê
- **[SQL One](../sql-one/)** — o SQL que o JPA escreve — e o que acontece quando a consulta dói
- **[Docker One](../docker-one/)** — a imagem que leva a API para fora da máquina do capítulo
- **[CI/CD One](../cicd-one/)** — o pipeline que o volume 2 assume quando a API já tem teste
- **[Linux One](../linux-one/)** — o terminal em que o `mvn` e o `docker` de fato rodam

## Licença

O código é MIT (Thiago Nogueira / Editora Pensar Bem). O texto, as capas e as artes dos livros são da editora.

— [Editora Pensar Bem](https://www.pensarbem.com.br) · [catálogo de tecnologia](https://www.pensarbem.com.br/tecnologia)

# Java One — código-fonte dos livros

<p align="center">
  <a href="README.md"><img src="https://img.shields.io/badge/PT-Português-009739?style=for-the-badge" alt="Português"></a>
  &nbsp;
  <a href="en/README.md"><img src="https://img.shields.io/badge/EN-English-6b7280?style=for-the-badge" alt="English"></a>
</p>


<p align="center">
  <a href="https://www.pensarbem.com.br/java-one"><img src="docs/covers/java-one.png" alt="Capa Java One Do primeiro println à API REST em produção" width="180"></a>
  <a href="https://www.pensarbem.com.br/java-one-v2"><img src="docs/covers/java-one-v2.png" alt="Capa Java One Volume 2 · Engenharia em produção" width="180"></a>
</p>

**Do primeiro println à API REST em produção — e depois à engenharia que segura o plantão.**

Acervo oficial de exemplos, Docker e projetos finais da série **Java One**, da [Editora Pensar Bem](https://www.pensarbem.com.br/tecnologia). O e-book não entra neste repositório: aqui está o código que o livro constrói, capítulo a capítulo, para você rodar, quebrar e consertar.

<p align="center">
  [![Prévia e compra](https://img.shields.io/badge/Pensar_Bem-prévia_e_compra-009739?style=for-the-badge)](https://www.pensarbem.com.br/java-one)
  [![Amazon](https://img.shields.io/badge/Amazon-comprar-FF9900?style=for-the-badge)](https://www.amazon.com.br/dp/B0HK8KY66C)
  [![English edition](https://img.shields.io/badge/English-edition-1D4ED8?style=for-the-badge)](https://www.pensarbem.com.br/java-one-en)
</p>

<p align="center">
  [![Prévia e compra](https://img.shields.io/badge/Pensar_Bem-prévia_e_compra-009739?style=for-the-badge)](https://www.pensarbem.com.br/java-one-v2)
  [![Amazon](https://img.shields.io/badge/Amazon-comprar-FF9900?style=for-the-badge)](https://www.amazon.com.br/dp/B0HRVFBHTW)
</p>

## Por que este repositório existe

Cada livro da Pensar Bem ensina construindo um sistema de verdade. Este repositório é o laboratório: pastas por capítulo, a versão do arquivo naquele ponto da história, o Dockerfile com as versões fixadas e, quando o volume fecha um sistema, o projeto final.

Palavras que o leitor busca e que este acervo cobre: código-fonte Java Spring Boot API REST JPA PostgreSQL JWT testes Docker.

## Volumes neste repositório

| Livro | Pasta | Página |
|---|---|---|
| [Java One · Do primeiro println à API REST em produção](pt/v1/) | [`pt/v1/`](pt/v1/) | [https://www.pensarbem.com.br/java-one](https://www.pensarbem.com.br/java-one) |
| [Java One · Volume 2 · Engenharia em produção](pt/v2/) | [`pt/v2/`](pt/v2/) | [https://www.pensarbem.com.br/java-one-v2](https://www.pensarbem.com.br/java-one-v2) |

## Como usar

1. Clone este repositório (ou baixe só o volume que está lendo).
2. Entre na pasta do volume, em português: `pt/v1`, `pt/v2`, …
3. Siga o `README.md` da pasta — o comando Docker está lá.
4. Abra a pasta `capitulos/` do capítulo que está lendo e rode o arquivo.

```bash
git clone <url-deste-repositorio> java-one
cd java-one/pt/v1
```

No PowerShell o volume do Docker é `"${PWD}:/projeto"`.

## O livro, não o zip

O PDF e o EPUB — com a história, os erros comentados e a prévia grátis — ficam em [pensarbem.com.br/tecnologia](https://www.pensarbem.com.br/tecnologia). Este código é o acompanhamento. Se um arquivo aparece em mais de um capítulo, a pasta de cada capítulo guarda a versão daquele ponto do livro.

### Java One — Do primeiro println à API REST em produção

Java do zero até uma API REST completa: Spring Boot, PostgreSQL, JPA, validação, JWT, testes e Docker. Um único projeto cresce capítulo a capítulo — nada de exemplos soltos, nada de teoria antes da hora.

Código em [`pt/v1/`](pt/v1/). Livro: [https://www.pensarbem.com.br/java-one](https://www.pensarbem.com.br/java-one).
### Java One — Volume 2 · Engenharia em produção

A API da Aurora Comércio sai do CRUD e entra em produção de verdade: limites de módulo, domínio de pedido, consulta que dói, cache, fila, consistência, OAuth2, teste de carga, observabilidade e a hora de extrair um serviço. O segundo volume de Java One — não é mais Spring Boot; é a decisão por trás do sistema que já está no ar.

Código em [`pt/v2/`](pt/v2/). Livro: [https://www.pensarbem.com.br/java-one-v2](https://www.pensarbem.com.br/java-one-v2).


## Idiomas

- **Português:** código em `pt/`, documentação neste README.
- **English:** [en/README.md](en/README.md). Quando a edição em inglês tem nomes de arquivo próprios, o código fica em `en/v1`, `en/v2`, …

## Licença

O código deste acervo está sob a licença MIT (Thiago Nogueira / Editora Pensar Bem). O texto, as capas e as artes dos livros são da editora e não entram neste repositório.

— [Editora Pensar Bem](https://www.pensarbem.com.br) · [catálogo de tecnologia](https://www.pensarbem.com.br/tecnologia)

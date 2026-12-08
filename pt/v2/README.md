# Java One — Volume 2 · Engenharia em produção

<p align="center">
  <a href="../../README.md"><img src="https://img.shields.io/badge/PT-Português-009739?style=for-the-badge" alt="Português"></a>
  &nbsp;
  <a href="../../en/README.md"><img src="https://img.shields.io/badge/EN-English-6b7280?style=for-the-badge" alt="English"></a>
</p>


<p align="center">
  <a href="https://www.pensarbem.com.br/java-one-v2">
    <img src="../../docs/covers/java-one-v2.png" alt="Capa do livro Java One Volume 2 · Engenharia em produção, Editora Pensar Bem" width="260">
  </a>
</p>


<p align="center">
  [![Prévia e compra](https://img.shields.io/badge/Pensar_Bem-prévia_e_compra-009739?style=for-the-badge)](https://www.pensarbem.com.br/java-one-v2)
  [![Amazon](https://img.shields.io/badge/Amazon-comprar-FF9900?style=for-the-badge)](https://www.amazon.com.br/dp/B0HRVFBHTW)
</p>

Código-fonte oficial para acompanhar o livro **Java One: Volume 2 · Engenharia em produção**. Exemplos por capítulo, ambiente Docker e o projeto que o livro constrói. O e-book (PDF/EPUB) fica em [https://www.pensarbem.com.br/java-one-v2](https://www.pensarbem.com.br/java-one-v2).

A API da Aurora Comércio sai do CRUD e entra em produção de verdade: limites de módulo, domínio de pedido, consulta que dói, cache, fila, consistência, OAuth2, teste de carga, observabilidade e a hora de extrair um serviço. O segundo volume de Java One — não é mais Spring Boot; é a decisão por trás do sistema que já está no ar.

## Como executar

Abra esta pasta no terminal. Com o Docker instalado e aberto:

```bash
docker build -t java-one-v2 .
docker run --rm -it -v "${PWD}:/projeto" java-one-v2 bash
```

No PowerShell o volume é `"${PWD}:/projeto"`.

Cada capítulo do livro tem uma pasta em `capitulos/` (ou o equivalente deste volume). Entre na pasta do capítulo que está lendo e rode o arquivo. O primeiro é:

`capitulos/ (16 arquivos)`

## O que tem neste volume

- `capitulos/` — um arquivo por exemplo, na ordem do livro
- `Dockerfile` — versões fixadas para repetir a saída da página
- projeto final, quando o volume fecha um sistema (`projeto-final/`, `projeto/` ou equivalente)

### Arquivos por capítulo

Os exemplos deste volume estão nas pastas de projeto listadas acima.


Se um arquivo aparece em mais de um capítulo, a pasta de cada capítulo guarda a versão daquele ponto do livro.

## Comprar o livro

- Página e prévia: [https://www.pensarbem.com.br/java-one-v2](https://www.pensarbem.com.br/java-one-v2)
- Catálogo de tecnologia: [https://www.pensarbem.com.br/tecnologia](https://www.pensarbem.com.br/tecnologia)
- Amazon: [https://www.amazon.com.br/dp/B0HRVFBHTW](https://www.amazon.com.br/dp/B0HRVFBHTW)

Série completa: [README da série](../../README.md).

Fonte: Editora Pensar Bem · https://www.pensarbem.com.br

# Java One — Do primeiro println à API REST em produção

<p align="center">
  <a href="../../README.md"><img src="https://img.shields.io/badge/PT-Português-009739?style=for-the-badge" alt="Português"></a>
  &nbsp;
  <a href="../../en/README.md"><img src="https://img.shields.io/badge/EN-English-6b7280?style=for-the-badge" alt="English"></a>
</p>


<p align="center">
  <a href="https://www.pensarbem.com.br/java-one">
    <img src="../../docs/covers/java-one.png" alt="Capa do livro Java One Do primeiro println à API REST em produção, Editora Pensar Bem" width="260">
  </a>
</p>


<p align="center">
  [![Prévia e compra](https://img.shields.io/badge/Pensar_Bem-prévia_e_compra-009739?style=for-the-badge)](https://www.pensarbem.com.br/java-one)
  [![Amazon](https://img.shields.io/badge/Amazon-comprar-FF9900?style=for-the-badge)](https://www.amazon.com.br/dp/B0HK8KY66C)
  [![English edition](https://img.shields.io/badge/English-edition-1D4ED8?style=for-the-badge)](https://www.pensarbem.com.br/java-one-en)
</p>

Código-fonte oficial para acompanhar o livro **Java One: Do primeiro println à API REST em produção**. Exemplos por capítulo, ambiente Docker e o projeto que o livro constrói. O e-book (PDF/EPUB) fica em [https://www.pensarbem.com.br/java-one](https://www.pensarbem.com.br/java-one).

Java do zero até uma API REST completa: Spring Boot, PostgreSQL, JPA, validação, JWT, testes e Docker. Um único projeto cresce capítulo a capítulo — nada de exemplos soltos, nada de teoria antes da hora.

## Como executar

Abra esta pasta no terminal. Com o Docker instalado e aberto:

```bash
docker build -t java-one .
docker run --rm -it -v "${PWD}:/projeto" java-one bash
```

No PowerShell o volume é `"${PWD}:/projeto"`.

Cada capítulo do livro tem uma pasta em `capitulos/` (ou o equivalente deste volume). Entre na pasta do capítulo que está lendo e rode o arquivo. O primeiro é:

`capitulos/02-primeiro-programa/App.java`

## O que tem neste volume

- `capitulos/` — um arquivo por exemplo, na ordem do livro
- `Dockerfile` — versões fixadas para repetir a saída da página
- projeto final, quando o volume fecha um sistema (`projeto-final/`, `projeto/` ou equivalente)

### Arquivos por capítulo

| Capítulo | Arquivos |
|---|---|
| `02-primeiro-programa` | `App.java`, `Saudacao.java` |
| `05-condicionais` | `Maioridade.java`, `Faixa.java` |
| `06-repeticoes` | `Precos.java`, `Soma.java` |
| `09-orientacao-a-objetos` | `Product.java` |
| `10-encapsulamento` | `Product.java` |
| `12-enums-e-records` | `Status.java`, `PaymentMethod.java`, `ProductResponse.java` |
| `13-excecoes` | `ProductNotFoundException.java` |
| `16-primeiro-projeto-spring` | `CatalogApplication.java`, `pom.xml`, `src/main/resources/application.properties`, `HelloController.java` |
| `17-primeira-api` | `ProductController.java` |
| `19-banco-de-dados` | `application.properties`, `pom.xml` |
| `20-spring-data-jpa` | `Product.java`, `application.properties` |
| `21-repository` | `ProductRepository.java`, `ProductRepositoryTest.java` |
| `22-service` | `ProductService.java`, `ProductNotFoundException.java`, `DuplicateProductException.java`, `ProductController.java` |
| `23-controller` | `ProductController.java` |
| `24-dtos` | `dto/ProductRequest.java`, `dto/ProductResponse.java`, `ProductService.java`, `ProductController.java` |
| `25-validacao` | `pom.xml`, `dto/ProductRequest.java`, `ProductController.java`, `SkuValido.java`, `SkuValidator.java` |
| `26-tratamento-de-erros` | `shared/exception/ApiExceptionHandler.java`, `shared/exception/ApiError.java`, `ApiExceptionHandler.java` |
| `27-paginacao` | `ProductController.java`, `ProductService.java`, `application.properties` |
| `28-filtros-e-buscas` | `ProductRepository.java`, `ProductSpecs.java`, `ProductService.java`, `dto/ProductFilter.java` |
| `29-relacionamentos-jpa` | `Product.java`, `Category.java`, `Order.java` |
| `31-spring-security` | `pom.xml`, `config/SecurityConfig.java`, `User.java`, `Role.java`, `AppUserDetailsService.java` |
| `32-jwt` | `pom.xml`, `security/JwtService.java`, `application.properties`, `security/JwtFilter.java`, `SecurityConfig.java`, `AuthController.java` |
| `33-usuarios-e-permissoes` | `OrderService.java`, `ApiExceptionHandler.java` |
| `35-testando-services` | `ProductServiceTest.java` |
| `36-testando-controllers` | `ProductControllerTest.java` |
| `37-testando-o-banco` | `ProductRepositoryTest.java`, `pom.xml`, `src/main/resources/db/migration/V1__criar_product.sql` |
| `38-openapi` | `pom.xml`, `ProductController.java`, `dto/ProductRequest.java`, `config/OpenApiConfig.java`, `SecurityConfig.java` |
| `39-clientes-http` | `src/test/http/products.http` |
| `42-docker-e-deploy` | `Dockerfile`, `docker-compose.yml`, `pom.xml`, `.github/workflows/ci.yml` |


Se um arquivo aparece em mais de um capítulo, a pasta de cada capítulo guarda a versão daquele ponto do livro.

## Comprar o livro

- Página e prévia: [https://www.pensarbem.com.br/java-one](https://www.pensarbem.com.br/java-one)
- Catálogo de tecnologia: [https://www.pensarbem.com.br/tecnologia](https://www.pensarbem.com.br/tecnologia)
- Amazon: [https://www.amazon.com.br/dp/B0HK8KY66C](https://www.amazon.com.br/dp/B0HK8KY66C)

Série completa: [README da série](../../README.md).

Fonte: Editora Pensar Bem · https://www.pensarbem.com.br

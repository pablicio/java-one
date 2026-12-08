# Java One — Volume 2: exemplos por capítulo

O volume 2 trabalha sobre a loja Aurora que você construiu no volume 1.
Os trechos do livro são recortes dessa loja; aqui ficam os exemplos que
rodam sozinhos e os arquivos de configuração completos.

Dentro do container do livro (Java 21):

```bash
cd capitulos/17-o-post-que-esperava
java PollerVirtual.java
```

| Pasta | O que roda ou o que é |
|---|---|
| `13-onde-a-jvm-gasta` | `RelatorioLento.java`: a formatação recriada a cada linha contra a corrigida. Grave um JFR com `jcmd` enquanto ele roda. |
| `17-o-post-que-esperava` | `PollerVirtual.java`: o poller de um fio contra um fio virtual por task. |
| `20-resiliencia` | `CapturaSelada.java`: `sealed` e `switch` com Approved, Declined e Unknown. |
| `28-evoluir-a-api` | `VersoesDoPedido.java`: o mesmo pedido em v1 e v2; `v1-por-versao.promql`. |
| `31-metrica-dashboard-e-slo` | `sli.promql` e `slo-alerta.yml`, a regra de queima do orçamento. |
| `32-rastro` | `application.yml`, `pom-tracing.xml`, `compose.yml` e `otel.yml` (coletor + Jaeger). |
| `34-pipeline-que-nao-e-teatro` | `.github/workflows/loja.yml`, o workflow completo. |
| `38-game-day` | `SemaforoBanco.java` (threads virtuais contra o pool), `blackfriday.js` (k6) e `falhas.sh` (Toxiproxy). |

Os arquivos `.java` usam o modo de arquivo único do Java 21: não precisam
de `javac` antes. O resto é configuração para copiar para a sua loja.

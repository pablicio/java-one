#!/bin/sh
# Capítulo 38 — as duas falhas do game day, com Toxiproxy entre a loja
# e o que ela chama. Rode só em homologação.
# O PagueBem some (aceita a conexão e nunca responde):
toxiproxy-cli toxic add paguebem -t timeout -a timeout=0 -n fora
# Dez minutos depois, devolva o PagueBem:
#   toxiproxy-cli toxic remove paguebem -n fora
# O Postgres fica lento:
toxiproxy-cli toxic add postgres -t latency -a latency=800 -n lento

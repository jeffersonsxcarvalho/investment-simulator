# API de Simulação de Investimentos

API desenvolvida para simular investimentos com base em produtos parametrizados, 
como produção temática para processo seletivo interno desenvolvedor backend Java.

## Tecnologias Usadas

- Java 21
- Quarkus (Alta performance e baixo consmo de memória)
- Hibernate ORM (Camada de persistência)
- SQLite (Banco de dados local e leve)
- RESTEasy Reactive (Para Endpoints REST)
- Flyway (DB Migration)

## Funcionalidades

- Simulação de investimento
- Persistência do histórico de simulações
- Consulta de simulações realizadas


## Endpoint principal

POST /simulacoes

Exemplo de requisição:

    {
        "clienteId": 2,
        "valor": 10000,
        "prazoMeses": 13,
        "tipoProduto": "LCI"
    }

Resposta:

    {
        "valorFinal": 11268.25,
        "produto": "CDB Premium"
    }

## Executa o projeto

No Bash

- mvnw quarkus:dev

No CMD do Windows

- mvnw.cmd quarkus:dev

A API ficara disponível em:

- http://localhost:8080


## Rodar testes

A cobertura de teste foi utilizando JaCoCo

Para executar os testes e gerar o relatório

No Bash

- mvnw test

No CMD do Windows

- mvnw.cmd test

O relatório ficará disponível em:

- target/jacoco-report/index.html


## Executar no Docker

Antes de usar o Docker, gere o build

No CMD

- mvnw clean package

Com Docker Desktop ligado, para fazer criar a imagem, no terminal digite:

- docker build -t simulador-investimentos .

Para rodar digite:

- docker run -p 8080:8080 simulador-investimentos

 
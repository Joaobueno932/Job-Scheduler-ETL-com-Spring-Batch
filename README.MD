## Job Scheduler – ETL com Spring Batch

## Visão Geral

Pipeline de ETL que lê CSV, transforma e grava em PostgreSQL, com agendamento.

## Funcionalidades

* Importação de CSV em chunk
* Validações e mapeamentos
* Agendamento com Spring Scheduler
* Relatórios de execução

## Tecnologias Utilizadas

* Java 21
* Spring Boot 3
* Spring Batch
* Spring Scheduler
* PostgreSQL
* JUnit 5

## Pré-requisitos

* JDK 21
* Docker
* Maven

## Como Executar

```bash
git clone https://github.com/seu-usuario/spring-batch-etl-java.git
cd spring-batch-etl-java
docker compose up -d
mvn spring-boot:run
```

## Scripts Disponíveis

* `mvn spring-boot:run`
* `mvn test`

## Estrutura do Projeto

```
src/main/java/.../batch/config/
src/main/java/.../batch/job/
src/main/resources/input/        # CSVs de exemplo
```

## Habilidades Demonstradas

* Processamento em lotes
* Observabilidade de jobs
* Integração com banco relacional
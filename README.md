# Sistema de Gerenciamento de Funcionários

Aplicativo Android desenvolvido em Java para gerenciamento de funcionários e salários.

O sistema permite realizar operações de cadastro, edição e exclusão de funcionários e salários, utilizando uma API desenvolvida em PHP e banco de dados MySQL.

## Funcionalidades

### Usuários

* Cadastro de usuários
* Login no sistema

### Funcionários

* Cadastro de funcionários
* Listagem de funcionários
* Edição de funcionários
* Exclusão de funcionários

### Salários

* Cadastro de salários
* Associação de salários a funcionários
* Listagem de salários
* Edição de salários
* Exclusão de salários

## Tecnologias Utilizadas

### Mobile

* Java
* Android Studio
* RecyclerView
* Retrofit
* Intent
* ConstraintLayout

### API

* PHP
* JSON

### Banco de Dados

* MySQL
* phpMyAdmin

## Estrutura do Projeto

```text
mobile-sistema-gerenciamento-funcionarios
│
├── app/                # Aplicação Android
├── api/                # Arquivos PHP da API
└── README.md
```

## Comunicação entre Aplicação e API

A aplicação Android utiliza a biblioteca Retrofit para consumir os endpoints da API desenvolvida em PHP.

Os dados são enviados e recebidos no formato JSON.

## Funcionalidades Implementadas

* Autenticação de usuários
* CRUD de funcionários
* CRUD de salários
* Integração Android com API PHP
* Integração com banco de dados MySQL
* Listagem dinâmica utilizando RecyclerView

## Objetivo do Projeto

Este projeto foi desenvolvido com o objetivo de praticar o desenvolvimento mobile Android utilizando Java, integração com APIs, manipulação de dados em banco de dados MySQL e consumo de serviços através do Retrofit.

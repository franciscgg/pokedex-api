# Pokédex TCG - Sistema de Coleção Pessoal

Sistema de gerenciamento de coleção pessoal de cartas Pokémon TCG, permitindo listar, visualizar e marcar Pokémon como capturados conforme você monta sua coleção física.

## 📋 Sobre o Projeto

A Pokédex TCG é uma aplicação desenvolvida para auxiliar colecionadores de cartas Pokémon a gerenciar sua coleção pessoal. O sistema permite:

- Listar todos os 1025 Pokémon disponíveis
- Visualizar informações detalhadas de cada Pokémon e suas formas
- Marcar Pokémon como "capturados" quando você adiciona a carta à sua coleção física
- Persistir dados dos Pokémon pesquisados em um banco de dados pessoal
- Facilitar a organização do seu fichário físico de cartas

## 🚀 Tecnologias Utilizadas

### Backend
- **Java 17+**
- **Spring Boot 3.x**
  - Spring Web (REST API)
  - Spring Data JPA
- **Maven** - Gerenciamento de dependências
- **Lombok** - Redução de código boilerplate
- **SLF4J** - Logging

### Banco de Dados
- **MariaDB** - Banco de dados relacional
- **Docker** - Containerização do banco de dados

### API Externa
- **PokéAPI** - Fonte de dados dos Pokémon (https://pokeapi.co/)

## 🏗️ Arquitetura

O projeto segue os princípios da **Arquitetura Limpa (Clean Architecture)**, organizado em camadas:

- **Domain**: Entidades e regras de negócio
- **Application**: Casos de uso e interfaces de gateway
- **Infrastructure**: Implementações de gateway, clientes HTTP e DTOs

## 📦 Estrutura do Projeto

```
src/main/java/com/franciscgg/pokedex/
├── application/
│   ├── gateway/
│   ├── rest/
│   └── usecase/
├── domain/
│   ├── exception/
│   └── [entidades]
├── infrastructure/
│   ├── client/
│   ├── config/
│   ├── dto/
│   └── gateway/
└── presentation/
```

## 🔧 Configuração e Execução

### Pré-requisitos
- Java 17 ou superior
- Maven 3.6+
- Docker e Docker Compose

### Executando o Banco de Dados
```bash
docker-compose up -d
```

### Executando a Aplicação
```bash
mvn spring-boot:run
```

## 🎯 Funcionalidades Principais

### ✅ Implementadas
- Busca de Pokémon por nome
- Integração com PokéAPI para obter dados de Pokémon e suas formas
- Extração de tipos de cada Pokémon
- Tratamento de erros e logging

### 🚧 Em Desenvolvimento
- Navegação sequencial por ID (1, 2, 3... até 1025)
- Marcação de Pokémon como "capturado"
- Persistência de dados no MariaDB
- Interface de listagem completa dos 1025 Pokémon
- Sistema de filtros e busca

## 🐛 Tratamento de Erros

O sistema possui tratamento para:
- `PokemonFormNotFoundException` - Quando a forma do Pokémon não é encontrada
- `IllegalArgumentException` - URLs inválidas da API
- `HttpClientErrorException.NotFound` - Recursos não encontrados na PokéAPI

## 📝 Exemplo de Uso da API

```bash
# Buscar Pokémon por nome
GET /pokemon/{name}
```

## 🤝 Contribuindo

Este é um projeto pessoal, mas sugestões são bem-vindas!

## 📄 Licença

Este projeto é de uso pessoal.

---

Desenvolvido com ☕ e 🎮 por [franciscgg](https://github.com/franciscgg)

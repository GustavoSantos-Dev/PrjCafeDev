# Café Dev - Sistema de Gestão

O **Café Dev** é uma **API REST** desenvolvida para a gestão de uma cafeteria, permitindo o controle centralizado de **clientes** e o registro de **pedidos** vinculados.

## Tecnologias Utilizadas
* **Java 17** e **Spring Boot 3**
* **Spring Data JPA**: Persistência e mapeamento objeto-relacional.
* **MySQL**: Banco de dados relacional.
* **Bean Validation**: Validação de integridade dos dados de entrada.
* **Springdoc OpenAPI**: Geração automática da documentação via **Swagger**.

## Estrutura de Arquivos e Pacotes
A organização do código segue o padrão de **arquitetura em camadas** para garantir escalabilidade e fácil manutenção:

* **config**: Configurações de **CORS** e **Swagger**.
* **controller**: Endpoints da API que gerenciam as requisições HTTP.
* **dto**: Objetos de transferência (**Records**) que definem o contrato da API.
* **model**: Entidades JPA que representam as tabelas no banco de dados.
* **repository**: Interfaces que herdam de `JpaRepository` para operações de CRUD.
* **service**: Camada de **lógica de negócio** e conversão entre Entity e DTO.

## Arquitetura e Design Patterns
O projeto implementa uma arquitetura **MVC** estrita com os seguintes padrões:

1. **Model/Entity**: Representação fiel das tabelas no MySQL.
2. **DTO (Data Transfer Object)**: Utilizado para desacoplar a API do modelo de dados, evitando a **exposição direta de entidades** e problemas de **recursão infinita** em relacionamentos `Many-to-One`.
3. **Repository Pattern**: Abstração total da complexidade das consultas SQL.
4. **Service Layer**: Centralização das **regras de negócio**, garantindo que os Controllers permaneçam focados apenas na recepção e resposta das requisições.

## Instruções de Configuração
1. **Banco de Dados**: Criar o esquema MySQL através do comando:
   `CREATE DATABASE cafedev_db;`
2. **Propriedades**: Ajustar as credenciais de acesso (**usuário e senha**) no arquivo:
   `src/main/resources/application.properties`
3. **Execução**: Iniciar a aplicação através da classe principal `PrjCafeteriaApplication` ou via terminal utilizando o comando:
   `.\mvnw spring-boot:run`

## Endpoints de API
A documentação interativa detalhando todos os métodos (**GET, POST, PUT, DELETE**) pode ser acessada em tempo de execução:

* **Swagger UI**: [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)

### Rotas Principais
* **Clientes**: `/api/clientes` (Suporta filtros por nome via Query String).
* **Pedidos**: `/api/pedidos` (Retorna dados completos incluindo o nome do cliente vinculado).
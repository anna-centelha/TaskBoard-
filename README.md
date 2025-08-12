# DIO - Criando seu Board de Tarefas com Java

Este repositório contém a implementação de um projeto de board de tarefas (Kanban) em modo texto, desenvolvido como parte de um desafio da [Digital Innovation One (DIO)](https://www.dio.me/).

O objetivo principal do projeto é aplicar e aprofundar os conhecimentos em arquitetura de software em camadas, demonstrando a separação de responsabilidades entre a interface do usuário (UI), a lógica de negócio (Service) e o acesso a dados (Persistence), utilizando Java puro com JDBC e Gradle.

---

### ✨ Funcionalidades

* **Gerenciamento de Boards:** Crie, selecione e exclua múltiplos boards de tarefas.
* **Colunas Dinâmicas:** Crie boards com colunas personalizadas (A Fazer, Fazendo, Feito, etc.), além das colunas padrão.
* **Gerenciamento de Cards:** Crie, mova, bloqueie, desbloqueie e cancele cards dentro de um board.
* **Visualização Detalhada:** Consulte o status completo de um board, os cards dentro de uma coluna específica ou os detalhes de um único card.
* **Persistência de Dados:** Todas as informações são salvas em um banco de dados MySQL.
* **Migrações Automáticas:** O esquema do banco de dados (criação de tabelas) é gerenciado automaticamente pela ferramenta **Liquibase**.

---

### 🛠️ Tecnologias e Conceitos Aplicados

* **Linguagem:** Java
* **Build Tool:** Gradle
* **Banco de Dados:** MySQL com JDBC (Java Database Connectivity)
* **Migrações de Banco:** Liquibase
* **Utilitários:** Lombok
* **Arquitetura:**
    * **UI Layer:** Interface com o usuário via terminal.
    * **Service Layer:** Camada que contém as regras de negócio.
    * **Persistence Layer:** Camada de acesso a dados, dividida em:
        * **DAO (Data Access Object):** Objetos responsáveis pela comunicação direta com o banco.
        * **DTO (Data Transfer Object):** Objetos para transferir dados de forma segura entre as camadas.
        * **Entities:** Classes que modelam as tabelas do banco de dados.

---

### 🚀 Como Executar o Projeto

#### 1. Pré-requisitos

* **JDK 17** ou superior.
* **MySQL Server** instalado e em execução.
* Uma IDE Java, como o **IntelliJ IDEA**.

#### 2. Configuração do Banco de Dados

1.  Crie um novo banco de dados (schema) no seu MySQL chamado `board`.
2.  Crie um usuário para a aplicação e dê a ele as permissões necessárias (recomendado):
    ```sql
    CREATE USER 'board'@'localhost' IDENTIFIED BY 'board';
    GRANT ALL PRIVILEGES ON board.* TO 'board'@'localhost';
    FLUSH PRIVILEGES;
    ```
    *Obs: As credenciais (`board`/`board`) podem ser alteradas no arquivo `ConnectionConfig.java`.*

#### 3. Executando a Aplicação

1.  Clone este repositório para a sua máquina.
2.  Abra o projeto na sua IDE (ela deve reconhecê-lo como um projeto Gradle).
3.  Aguarde a IDE baixar todas as dependências do Gradle.
4.  Localize e execute o método `main` na classe `Main.java`.

Na primeira execução, o Liquibase criará automaticamente todas as tabelas necessárias no banco de dados. Em seguida, o menu principal da aplicação aparecerá no seu terminal.

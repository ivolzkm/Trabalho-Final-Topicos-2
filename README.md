````markdown
# PedidoInternoImpressao

Aplicação desktop em Java para criação de pedidos internos relacionados à solução de problemas específicos ao contrato de terceirização de impressão.

O projeto foi desenvolvido como trabalho final da disciplina **Tópicos Especiais em Programação II**, do curso de **Informática Biomédica - UFCSPA**.

## Objetivo

Implementar uma aplicação local, multiusuário, seguindo o padrão **MVC Desktop**, permitindo que usuários autenticados registrem pedidos internos de atendimento para problemas com impressoras terceirizadas.

## Funcionalidades

- Autenticação de usuário.
- Liberação da criação de pedidos somente após login válido.
- Cadastro de pedido interno de impressão.
- Persistência dos dados em banco MySQL/MariaDB.
- Registro automático da data de criação do pedido.
- Exibição de mensagens de sucesso e erro por caixas de diálogo.
- Limpeza dos campos após cadastro bem-sucedido.
- Troca de usuário durante a execução do sistema.
- Saída da aplicação com confirmação.
- Exibição do usuário logado, data e horário em tempo real.

## Tecnologias utilizadas

- Java
- Java Swing
- MVC Desktop
- MySQL/MariaDB
- JDBC
- MigLayout
- Eclipse IDE
- Git/GitHub

## Arquitetura

O projeto segue a separação em camadas do padrão MVC:

```text
src/
├── controller/
│   └── Controladores da aplicação
├── dao/
│   └── Classes responsáveis pelo acesso ao banco de dados
├── model/
│   └── Entidades do sistema
├── view/
│   └── Telas e componentes gráficos
└── util/
    └── Classes auxiliares, como conexão com banco
````

## Modelo de dados

O sistema utiliza tabelas para armazenar usuários e pedidos internos.

Estrutura sugerida:

```sql
CREATE DATABASE pedido_interno_impressao;

USE pedido_interno_impressao;

CREATE TABLE usuario (
    id_usuario INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    login VARCHAR(50) NOT NULL UNIQUE,
    senha VARCHAR(100) NOT NULL
);

CREATE TABLE pedido_interno (
    id_pedido INT AUTO_INCREMENT PRIMARY KEY,
    id_usuario INT NOT NULL,
    sala VARCHAR(50) NOT NULL,
    predio VARCHAR(50) NOT NULL,
    ramal VARCHAR(20) NOT NULL,
    assunto VARCHAR(150) NOT NULL,
    descricao TEXT NOT NULL,
    anexo VARCHAR(255),
    data_criacao DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_usuario) REFERENCES usuario(id_usuario)
);
```

## Dados do pedido interno

Cada pedido deve armazenar, no mínimo:

* Usuário responsável pelo pedido.
* Sala.
* Prédio.
* Ramal.
* Assunto.
* Descrição do problema.
* Caminho ou nome do arquivo anexado, quando houver.
* Data e hora de criação.

## Como executar o projeto

1. Clone o repositório:

```bash
git clone https://github.com/SEU_USUARIO/PedidoInternoImpressao.git
```

2. Importe o projeto no Eclipse:

```text
File > Import > Existing Projects into Workspace
```

3. Crie o banco de dados executando o script SQL do projeto.

4. Configure os dados de conexão com o banco na classe responsável pela conexão JDBC.

Exemplo:

```java
private static final String URL = "jdbc:mysql://localhost:3306/pedido_interno_impressao";
private static final String USUARIO = "root";
private static final String SENHA = "sua_senha";
```

5. Execute a classe principal da aplicação.

## Organização recomendada do repositório

```text
PedidoInternoImpressao/
├── src/
├── lib/
├── sql/
│   └── script_banco.sql
├── img/
├── README.md
└── .gitignore
```

## Requisitos acadêmicos atendidos

* Aplicação local e multiusuário.
* Padrão MVC Desktop.
* Interface gráfica com Java Swing.
* Uso do gerenciador de layout MigLayout.
* Uso de imagens e/ou ícones.
* Autenticação de usuário.
* Criação de pedido interno.
* Persistência em MySQL/MariaDB.
* Tratamento de exceções com caixas de diálogo.
* Troca de usuário.
* Saída com confirmação.
* Exibição do usuário logado, data e horário em tempo real.

## Status do projeto

Em desenvolvimento.

## Autor

**Ivo Ricardo Lozekam Junior**
Bacharelado em Informática Biomédica - UFCSPA

```
```

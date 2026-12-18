# Kronos Manager

![Status](https://img.shields.io/badge/status-em%20desenvolvimento-orange)

Sistema desktop para controle de entrada, cadastro de alunos/clientes e funcionários, e registro de pagamentos mensais em pequenas empresas.

## Status do projeto

🚧 **Em desenvolvimento**

## Tecnologias

- Java
- Java Swing (interface gráfica)
- JDBC (conexão com o banco)
- MySQL e MySQL Workbench
- NetBeans IDE
- Git e GitHub
- UML (diagrama de classes)
- Figma (protótipo das telas)

## Time de desenvolvedores

- [Brena Teófilo]


## Objetivo do software

O Kronos Manager foi pensado para ajudar pequenas empresas, como academias, a manter um fluxo eficiente e organizado. Ele registra a entrada de alunos/clientes e funcionários, mantém o cadastro dos usuários e controla os pagamentos mensais, guardando o histórico de dia e hora de cada entrada.

### Usuários e permissões

| Perfil | Permissões |
|---|---|
| Gerente | Cadastra funcionários e tem acesso a todo o sistema |
| Recepção | Cadastra alunos e registra pagamentos |

## Funcionalidades (requisitos)

### Requisitos funcionais

| Código | Funcionalidade | Situação |
|---|---|---|
| RF001 | Cadastro de funcionários (nome, telefone, endereço, função e senha de acesso) | ✅ Implementado |
| RF002 | Cadastro de alunos (nome, endereço, plano, telefone, idade, deficiência/doença e senha única aleatória) | ✅ Implementado |
| RF003 | Edição do cadastro: exclusão, atualização, visualização e edição | 🚧 Em desenvolvimento (visualização pronta) |
| RF004 | Filtros: funcionário cadastrado tem acesso gratuito à empresa | 🚧 Em desenvolvimento |
| RF005 | Relatório de funcionários e alunos com dia e hora de entrada | 🚧 Em desenvolvimento (histórico de entradas pronto) |
| RF006 | Alertas: notificação de pagamento pendente | 🚧 Em desenvolvimento |
| RF007 | Configurações: dados da empresa (nome, endereço, telefone, responsável) | 🚧 Em desenvolvimento |

### Requisitos não funcionais

| Código | Requisito | Situação |
|---|---|---|
| RNF001 | Registrar a entrada em no máximo 1 segundo e suportar aumento de dados | 🚧 Em desenvolvimento |
| RNF002 | Bloquear o login após 5 tentativas malsucedidas | 🚧 Em desenvolvimento |
| RNF003 | Salvar os dados para que não sejam perdidos após falhas inesperadas | ✅ Dados gravados no MySQL |

### Futuro

Integração com catracas ou leitores de acesso.

## Banco de dados

O banco `kronos_manager` possui três tabelas, correspondentes às classes do diagrama:

- `User`: funcionários e alunos
- `Access`: registros de entrada (usuário, data e hora)
- `Payment`: pagamentos (usuário, valor e data)

O script de criação está em `kronos_manager.sql`.

## Como executar

1. Instale o Java (JDK), o MySQL e o NetBeans.
2. No MySQL Workbench, abra e execute o script `kronos_manager.sql`.
3. Abra o projeto no NetBeans (**File > Open Project**).
4. Em `src/br/com/kronos/factory/ConnectionFactory.java`, ajuste `USER` e `PASSWORD` para o seu MySQL.
5. Confirme que o conector `mysql-connector-j` (pasta `lib`) está em **Libraries**.
6. Execute o projeto (**Run**).

## Estrutura do projeto

```
src/
├── br/com/kronos/model     (User, Access, Payment)
├── br/com/kronos/dao       (UserDAO, AccessDAO, PaymentDAO)
├── br/com/kronos/factory   (ConnectionFactory)
├── br/com/kronos/view      (MainFrame)
└── kronosmanager           (KronosManager - classe principal)
```

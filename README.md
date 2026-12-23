# LeiloesTDSat

## Descrição do projeto

O LeiloesTDSat é um sistema desktop desenvolvido em Java para auxiliar nas rotinas de uma casa de leilões. O sistema permite cadastrar, consultar e vender produtos, utilizando um banco de dados MySQL para armazenar as informações.

## Funcionalidades

- Cadastro de produtos com validação dos dados.
- Listagem de produtos cadastrados.
- Venda de produtos por meio do ID.
- Atualização automática do status para "Vendido".
- Consulta dos produtos vendidos.
- Integração com banco de dados MySQL.

## Configuração do banco de dados

1. Instale e inicie o MySQL Server.
2. Abra o MySQL Workbench.
3. Importe o arquivo `database/uc11.sql`.
4. A conexão utiliza o arquivo externo `db.properties`, conforme o modelo `db.properties.example`.
5. Mantenha as credenciais de acesso ao banco fora do repositório público.

## Tecnologias utilizadas

- Java
- Java Swing
- MySQL 8
- JDBC
- MySQL Connector/J 8.0.21
- Apache NetBeans IDE 31
- Git e GitHub

## Estrutura do projeto

- `src/`: código-fonte Java e telas do sistema.
- `database/`: script SQL do banco de dados.
- `lib/`: biblioteca de conexão JDBC.
- `nbproject/`: configurações do projeto NetBeans.
- `db.properties.example`: modelo de configuração da conexão.

## Execução

Abra o projeto no Apache NetBeans, confirme a configuração do JDK e do banco de dados e execute a classe principal `cadastroVIEW`.

## Repositório

https://github.com/petcombom-ctrl/LeiloesTDSat

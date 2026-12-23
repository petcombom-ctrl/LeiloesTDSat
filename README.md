# LeiloesTDSat

## Descrição do projeto

O LeiloesTDSat é um sistema desktop desenvolvido em Java para auxiliar nas rotinas de uma casa de leilões. O sistema permite cadastrar, consultar e vender produtos, utilizando um banco de dados MySQL para armazenar as informações.

## Funcionalidades

- Cadastro de produtos com validação dos dados.
- Listagem de produtos cadastrados.
- Venda de produtos por meio do ID.
- Atualização automática do status para "Vendido".
- Prevenção de nova venda de produtos já vendidos.
- Consulta dos produtos vendidos em tela específica.
- Navegação entre as telas de listagem e consulta de vendas.
- Integração com banco de dados MySQL.

## Configuração do banco de dados

1. Instale e inicie o MySQL Server.
2. Abra o MySQL Workbench.
3. Para uma instalação inicial, execute o script `database/uc11.sql`.
4. A conexão utiliza o arquivo externo `db.properties`, conforme o modelo `db.properties.example`.
5. O arquivo de configuração deve estar localizado em:

   `%USERPROFILE%\.leiloes-tdsat\db.properties`

6. Mantenha as credenciais de acesso ao banco fora do repositório público.

**Atenção:** o script `database/uc11.sql` contém o comando `DROP TABLE IF EXISTS produtos`, que remove a tabela existente antes de recriá-la. Portanto, utilize-o somente na instalação inicial ou após realizar backup dos dados. Não execute novamente em um banco que contenha informações que deseja preservar.

### Dados utilizados na demonstração

O banco de dados MySQL armazena os produtos cadastrados e as alterações realizadas durante a utilização do sistema, incluindo a atualização do status dos produtos vendidos.

Para a demonstração das funcionalidades, o arquivo prfeserva os registros atuais do banco de dados, permitindo verificar produtos com status "A Venda" e "Vendido".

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

[https://github.com/petcombom-ctrl/LeiloesTDSat](https://github.com/petcombom-ctrl/LeiloesTDSat)

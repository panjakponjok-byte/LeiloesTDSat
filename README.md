# LeiloesTDSat

Projeto desktop para uma casa de leilões. A proposta é cadastrar produtos e consultar os itens disponíveis para venda ou já vendidos, com nome, valor e situação.

## Tecnologias

- Java e Swing para a aplicação e as telas.
- MySQL e JDBC (MySQL Connector/J) para acesso aos dados.
- Apache NetBeans e Ant para organizar e compilar o projeto.

## Estado inicial

O projeto contém as telas de cadastro e listagem. Os métodos de cadastro e consulta em `ProdutosDAO` ainda estão em desenvolvimento. O banco previsto é `uc11`, com a tabela `produtos`.

Para compilar, abra o projeto no NetBeans com um JDK compatível com Java 18. Os drivers locais da pasta `lib` e o script do banco fazem parte do material complementar e não estão versionados aqui.

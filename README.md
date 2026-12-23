# LeiloesTDSat

Aplicativo desktop para cadastrar produtos de uma casa de leilões e consultar todos os itens, tanto os vendidos quanto os disponíveis. Cada registro mostra ID, nome, valor e situação.

## Tecnologias

Java 17, Swing, FlatLaf, Apache NetBeans com Ant, MySQL 8.4 e JDBC (MySQL Connector/J).

## Configuração em outro computador

1. Extraia a entrega completa. O ZIP da atividade contém o arquivo `uc11.sql` e a pasta `LeiloesTDSat` com as dependências. Se usar apenas o GitHub, coloque `flatlaf-3.6.1.jar` e `mysql-connector-j-9.5.0.jar` na pasta `lib` do projeto e use o SQL do material complementar.
2. No MySQL Workbench, conecte-se ao servidor local com TLS na porta 3306. Crie um esquema vazio com `CREATE DATABASE uc11_leiloes CHARACTER SET utf8mb4;` e selecione-o com `USE uc11_leiloes;`. Execute `uc11.sql` nesse esquema **uma única vez**. Se o nome já existir, escolha outro e ajuste a configuração abaixo.
3. Crie um usuário local no MySQL com senha e permissões `SELECT`, `INSERT` e `UPDATE` (somente coluna `status`) na tabela `produtos`. Se já usava a atividade 2, acrescente a permissão de atualização. Na pasta do usuário do sistema operacional, crie a pasta `.leiloes`. Copie `banco.properties.example` para ela e renomeie a cópia para `banco.properties`. No Windows, o caminho final é `%USERPROFILE%\.leiloes\banco.properties`. Informe o esquema, o usuário e a senha do MySQL. Salve em UTF-8 sem BOM e não compartilhe esse arquivo.
4. No NetBeans, abra a pasta `LeiloesTDSat` e execute com F6. A tela inicial é `cadastroVIEW`.

## Conferência

Clique em **Consultar Produtos**. Após a importação, aparecem quatro produtos. Clique em **Voltar**, informe um nome e um valor em reais inteiros positivos, por exemplo `Bicicleta` e `350`. Clique em **Salvar**. Após a confirmação, consulte novamente: o novo produto aparece no fim da lista com o status `A Venda`.

O banco fornecido usa `INT` para o valor. Não digite o símbolo da moeda nem centavos. Se o cadastro não for confirmado, confira o serviço MySQL, a configuração e as permissões. Consulte a lista antes de repetir o envio.

## Venda

Em **Consultar Produtos**, selecione um item com status `A Venda` ou informe o ID. Clique em **Vender** e confira o nome antes de confirmar. O status passa para `Vendido`. O botão **Consultar Vendas** abre a lista somente dos produtos vendidos. Clique em **Voltar** para retornar à listagem geral.

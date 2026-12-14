# Controle de Lançamentos — Mini Projeto de Herança em Java

Aplicação local simples com **backend em Java puro** (`com.sun.net.httpserver.HttpServer`) e **frontend em HTML, CSS e JavaScript**, criada para praticar **herança** e **polimorfismo** na prática.

## Objetivo

Demonstrar como uma classe base abstrata (`Lancamento`) centraliza atributos comuns (`id`, `descricao`, `valorTotal`) enquanto subclasses especializam regras de negócio:

- **`Lancamento` (`abstract`):** define o contrato comum e os métodos abstratos `getTipo()` e `valorMes()`.
- **`LancamentoAvulso`:** representa um gasto único; o impacto no mês (`valorMes()`) corresponde ao valor total.
- **`LancamentoParcelado`:** adiciona o atributo `parcelas` e sobrescreve `valorMes()` dividindo o valor total pela quantidade de parcelas.

## Estrutura do Projeto

```text
MiniProjetoJavaHeranca/
 ├── src/
 │    ├── Lancamento.java
 │    ├── LancamentoAvulso.java
 │    ├── LancamentoParcelado.java
 │    └── App.java
 ├── public/
 │    └── index.html
 ├── .gitignore
 └── README.md

# 📚 Livraria — Desbravando Java e Orientação a Objetos

Projeto prático desenvolvido durante o estudo do livro **Desbravando Java e Orientação a Objetos: Um guia para o iniciante da linguagem**, escrito por **Rodrigo Turini** e publicado pela **Casa do Código**.

O sistema simula o domínio de uma livraria com cadastro de produtos (livros físicos, e-books, minilivros e revistas), regras de desconto, carrinho de compras e registro de vendas, evoluindo passo a passo conforme novos conceitos de Orientação a Objetos e recursos do Java são introduzidos.

---

## 🎯 Conceitos Praticados

- [x] **Fundamentos do Java:** variáveis, tipos primitivos, operadores, condicionais e laços de repetição
- [x] **Introdução à Orientação a Objetos:** classes, objetos, atributos, métodos e construtores
- [x] **Encapsulamento:** modificadores de acesso, getters/setters e proteção de regras de negócio
- [x] **Herança e Polimorfismo:** reutilização de código, sobrescrita de métodos (`@Override`) e sobrecarga
- [x] **Classes Abstratas e Interfaces:** contratos com `Produto` e `Promocional`, e comparação entre herança e composição
- [x] **Organização em Pacotes:** estruturação de pacotes (`br.com.casadocodigo.livraria`) e visibilidade
- [ ] **Exceções:** tratamento com `try/catch`, pilha de execução e exceções customizadas (`AutorNuloException`)
- [ ] **Bibliotecas Essenciais:** `java.lang` (`Object`, `String`, `equals`, `toString`) e **Collections** (`List`, `Set`, `Map`)
- [ ] **Recursos do Java 8:** expressões Lambda, `forEach`, `Comparator` e API de **Streams**

---

## 🏗️ Arquitetura do Domínio

Principais entidades e contratos modelados no projeto:

| Componente | Tipo | Responsabilidade |
| :--- | :--- | :--- |
| `Produto` | Interface | Contrato base para qualquer item vendável na livraria |
| `Promocional` | Interface | Define a capacidade de aplicar descontos percentuais |
| `Livro` | Classe Abstrata | Estrutura comum de livros (nome, descrição, valor, ISBN, autor) |
| `LivroFisico` / `Ebook` / `MiniLivro` | Classes | Especializações de `Livro` com regras próprias de taxa e desconto |
| `Revista` | Classe | br.com.casadocodigo.livraria.produtos.Produto alternativo que implementa `Produto` e `Promocional` |
| `Autor` / `Editora` | Classes | Entidades associadas aos produtos por composição |
| `CarrinhoDeCompras` | Classe | Gerencia a coleção de produtos adicionados e soma o valor total |

---

## 🚀 Como Executar o Projeto

### Pré-requisitos
- **JDK** (Java Development Kit) instalado (versão 8 ou superior)
- Uma IDE de sua preferência (IntelliJ IDEA, Eclipse ou VS Code) ou terminal

### Passo a passo

1. Clone o repositório:
   ```bash
   git clone [https://github.com/Peruchi44/JavaExercises.git](https://github.com/Peruchi44/NOME-DO-REPOSITORIO.git)

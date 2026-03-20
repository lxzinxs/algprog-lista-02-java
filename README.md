# 🚀 Exercícios de Lógica de Programação - Java (Faculdade Una)

Este repositório contém as soluções desenvolvidas para a lista de exercícios de introdução à programação em Java. O foco das atividades é consolidar o entendimento sobre entrada e saída de dados, manipulação de variáveis e operadores aritméticos.

---

## 📂 Estrutura do Projeto

Os arquivos estão organizados por número de exercício, seguindo as boas práticas de nomenclatura da linguagem.

| Arquivo | Descrição do Problema | Conceitos Aplicados |
| :--- | :--- | :--- |
| **Exercicio_01** | Programa que solicita um número e exibe uma mensagem de confirmação. | `Scanner`, `System.out.println` |
| **Exercicio_02** | Calculadora que solicita dois números e exibe Soma, Subtração e Multiplicação. | Operadores aritméticos (+, -, *) |
| **Exercicio_03** | Cálculo de média aritmética simples a partir de 4 notas bimestrais. | Precedência de operadores e tipo `double` |
| **Exercicio_04** | Sistema para postos de combustíveis que calcula o valor total da venda. | Cálculo de ponto flutuante (Moeda) |
| **Exercicio_05** | Planejador de custos para "Eurotrip" em grupo para 3 destinos europeus. | Acumuladores e lógica de somatório |

---

## 📝 Detalhamento dos Exercícios

### 1. Interação Básica
O objetivo é garantir que o ambiente Java esteja configurado corretamente e que a leitura do teclado via `Scanner` funcione sem interrupções.

### 2. Operações Matemáticas
Demonstra como realizar múltiplos cálculos utilizando os mesmos dados de entrada e armazenando os resultados em variáveis distintas para exibição limpa.

### 3. Média de Notas
Utiliza a lógica de média aritmética. 
> **Nota:** Recomenda-se o uso de `double` para as notas para suportar valores decimais (ex: 7.5).

### 4. Venda de Combustível
Um exercício focado em lógica comercial. O programa multiplica o preço do litro pela quantidade vendida, simulando o funcionamento de uma bomba de combustível.

### 5. Sistema Eurotrip
O exercício mais robusto da lista. Ele solicita:
* Preço da viagem e quantidade de pessoas para **Alemanha**, **Portugal** e **Itália**.
* Ao final, consolida o **total de passageiros** e o **valor total investido** pelo grupo.

---

## ⚙️ Como Executar os Programas

### Pré-requisitos
* **JDK (Java Development Kit)** instalado (versão 11 ou superior).
* Um terminal (PowerShell, CMD ou Terminal do VS Code).

### Passo a Passo
1. Clone este repositório ou baixe os arquivos `.java`.
2. Abra o terminal na pasta onde os arquivos estão salvos.
3. Compile o arquivo desejado:
   ```bash
   javac Exercicio_05.java

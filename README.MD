# Calculadora de Frete - Strategy Design Pattern

[![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)]()
[![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white)]()
[![Bootcamp](https://img.shields.io/badge/Challenge-Bootcamp-282c34?style=for-the-badge)]()

## 📌 Sumário

* [1. Sobre o Projeto](#1-sobre-o-projeto)
* [2. Estrutura da Arquitetura](#2-estrutura-do-projeto)
* [3. O Padrão Strategy: Como Funciona?](#3-o-padrão-strategy-como-funciona)
    * [3.1 O Problema (Abordagem Legada)](#31-a-abordagem-simples)
    * [3.2 A Solução (Abordagem Strategy)](#32-solução-com-strategy)
* [4. Como Executar](#4-como-executar)
* [5. Exemplo de Uso](#5-exemplo-de-uso)

> Uma aplicação Java console-based simples  desenvolvida para simular o cálculo de fretes, demonstrando a aplicação prática de padrões de projeto e princípios de Programação Orientada a Objetos (POO).

## 1. Sobre o Projeto

Este projeto consiste em um sistema em Java puro que calcula custos de envio com base em diferentes transportadoras. O principal objetivo é demonstrar a transição de um código rígido e fortemente acoplado (legado) para uma arquitetura flexível, escalável e de fácil manutenção utilizando o **Strategy Design Pattern**.

Além de ser uma excelente oportunidade para entender a injeção de dependências e polimorfismo.
## 2. Estrutura do Projeto

O projeto utiliza **Maven** para o gerenciamento de dependências e build, e está estruturado focando na separação clara de responsabilidades:

```text
src/main/java/com/shipping/
├── App.java                          # Ponto de entrada (Cliente) da aplicação
├── context/
│   └── ShippingCalculator.java       # Classe de contexto que interage com as estratégias
├── legacy/
│   └── ShippingCalculatorLegacy.java # Implementação antiga (com múltiplos if/else)
└── strategy/
    ├── ShippingStrategy.java         # Interface que define o contrato de cálculo
    ├── DefaultShipping.java          # Classe abstrata com os atributos e comportamentos comuns
    └── impl/
        ├── CorreiosShipping.java     # Estratégia concreta para os Correios
        ├── JadlogShipping.java       # Estratégia concreta para a Jadlog
        └── LoggiShipping.java        # Estratégia concreta para a Loggi
```

## 3. O Padrão Strategy: Como Funciona?

O padrão **Strategy** é um padrão de design comportamental que permite definir uma família de algoritmos, encapsular cada um deles e torná-los intercambiáveis. Ele permite que o algoritmo varie independentemente dos clientes que o utilizam.

### 3.1 A Abordagem simples
No pacote `legacy/`, o cálculo dependia de múltiplas condicionais para determinar a transportadora. Adicionar uma nova transportadora significava modificar a classe principal, violando o princípio **Open/Closed (OCP)** do SOLID.

### 3.2 Solução com Strategy
1. **Contrato:** Criamos a interface `ShippingStrategy` que obriga as classes a implementarem um método de cálculo.
2. **Reuso de Código:** A classe abstrata `DefaultShipping` herda os atributos comuns a todas as transportadoras (como taxas e custos adicionais), aplicando conceitos de herança e reaproveitamento.
3. **Estratégias Concretas:** As regras de negócio individuais foram isoladas nas classes do pacote `impl/`.
4. **Contexto:** A classe `ShippingCalculator` agora só precisa receber (injetar) a estratégia desejada em tempo de execução e solicitar o cálculo, sem precisar conhecer a lógica interna da transportadora.

<div align="center">

  <!-- Substitua pelo caminho do seu diagrama -->
  <img src="assets/Strategy-class-diagram.png" alt="Diagrama do Strategy Pattern" width="600">

*Representação visual da arquitetura Strategy no projeto.*
</div>

## 4. Como Executar

É necessário ter o **Java (JDK 21 ou superior)** e o **Maven** instalados em sua máquina.

1. Clone este repositório:
   ```bash
   git clone https://github.com/mainardoFarias/strategy-pattern-shipping-calculator.git
   ```
2. Navegue até a pasta do projeto:
   ```bash
   cd shipping-calculator-app
   ```
3. Compile o projeto com o Maven:
   ```bash
   mvn clean install
   ```
4. Execute a classe principal (`App.java`) através da sua IDE favorita (IntelliJ IDEA recomendado) ou pelo terminal.
   ```bash
   mvn exec:java -Dexec.mainClass="com.shipping.App"
   ```

## 5. Exemplo de Uso

```java
// Instanciando as estratégias com seus respectivos parâmetros de custo
CorreiosShipping correios = new CorreiosShipping(0.30, 25);
ShippingCalculator calculator = new ShippingCalculator();

// Definindo a estratégia em tempo de execução
calculator.setShippingStrategy(correios);

// Calculando o frete
double cost = calculator.calculateCost(10);
System.out.printf("> Correios: R$%.2f", cost);
```

---
# 🚗 Atividade em Dupla: Padrões de Projeto Creational (Factory Method & Abstract Factory)

Este repositório contém a implementação prática dos padrões de projeto criacionais **Factory Method** e **Abstract Factory** em Java (com interface gráfica **Java Swing** e execução via linha de comando), desenvolvida para a atividade acadêmica.

---

## 📋 Sumário
1. [Visão Geral do Projeto](#-visão-geral-do-projeto)
2. [Estrutura do Projeto e Pacotes](#-estrutura-do-projeto-e-pacotes)
3. [Parte 1: Factory Method](#-parte-1-factory-method)
4. [Parte 2: Abstract Factory](#-parte-2-abstract-factory)
5. [Parte 3: O Desafio (Inclusão da Categoria SUV)](#-parte-3-o-desafio-inclusão-da-categoria-suv)
6. [Análise da Parte 3 (Trade-offs e Princípio Aberto/Fechado - OCP)](#-análise-da-parte-3-trade-offs-e-princípio-abertofechado---ocp)
7. [Diagrama de Classes UML (PlantUML & Mermaid)](#-diagrama-de-classes-uml-plantuml--mermaid)
8. [Como Compilar e Executar](#-como-compilar-e-executar)
   - [Interface Gráfica Java Swing](#1-execução-com-interface-gráfica-swing)
   - [Modo Console](#2-execução-via-terminal-console)

---

## 🎯 Visão Geral do Projeto

O objetivo deste projeto é demonstrar a aplicação prática de dois padrões de projeto criacionais clássicos da Gang of Four (GoF):

* **Factory Method (Parte 1)**: Encapsula a criação de um produto individual (`Veiculo`: `Carro` ou `Moto`) em um método fábrica (`VeiculoFactory`), permitindo que o cliente instancie objetos sem utilizar o operador `new` diretamente sobre as classes concretas.
* **Abstract Factory (Parte 2 & 3)**: Fornece uma interface (`MontadoraFactory`) para criar famílias de objetos relacionados ou dependentes (`Sedan`, `Hatch` e `SUV`) sem especificar suas classes concretas (`FiatFactory` vs `VolksFactory`).

---

## 📁 Estrutura do Projeto e Pacotes

```text
Atividade/
├── src/
│   ├── factorymethod/             # [PARTE 1] Padrão Factory Method
│   │   ├── Veiculo.java           # Interface Produto
│   │   ├── Carro.java             # Produto Concreto (Carro)
│   │   ├── Moto.java              # Produto Concreto (Moto)
│   │   └── VeiculoFactory.java    # Criador Concreto (Factory Method)
│   │
│   ├── abstractfactory/           # [PARTE 2 & 3] Padrão Abstract Factory
│   │   ├── Sedan.java             # Abstract Product (Sedan)
│   │   ├── Hatch.java             # Abstract Product (Hatch)
│   │   ├── SUV.java               # Abstract Product (SUV - Parte 3)
│   │   ├── FiatCronos.java        # Concrete Product (Sedan Fiat)
│   │   ├── FiatArgo.java          # Concrete Product (Hatch Fiat)
│   │   ├── FiatPulse.java         # Concrete Product (SUV Fiat - Parte 3)
│   │   ├── VolksVirtus.java       # Concrete Product (Sedan Volks)
│   │   ├── VolksPolo.java         # Concrete Product (Hatch Volks)
│   │   ├── VolksTCross.java       # Concrete Product (SUV Volks - Parte 3)
│   │   ├── MontadoraFactory.java  # Abstract Factory Interface
│   │   ├── FiatFactory.java       # Concrete Factory (Fiat)
│   │   └── VolksFactory.java      # Concrete Factory (Volkswagen)
│   │
│   ├── gui/                       # Interface Gráfica Java Swing
│   │   └── SwingApp.java          # Aplicação GUI Swing para testes interativos
│   │
│   └── Main.java                  # Classe Cliente (Console & Launcher GUI)
├── diagrama_classes.puml          # Diagrama de Classes em Linguagem UML (PlantUML)
├── README.md                      # Documentação detalhada e Diagramas de Classe
└── bin/                           # Arquivos compilados (.class)
```

---

## 🏎️ Parte 1: Factory Method

### Descrição
Foi definida a interface `Veiculo` contendo o método `void exibirDetalhes()`. As classes `Carro` e `Moto` implementam essa interface.

A classe `VeiculoFactory` possui o método estático:
```java
public static Veiculo criarVeiculo(String tipo)
```
- Se o parâmetro for `"CARRO"`, retorna uma nova instância de `Carro`.
- Se for `"MOTO"`, retorna uma nova instância de `Moto`.

### Teste no Cliente
Na classe [Main.java](file:///c:/Users/guilh/Downloads/Atividade/src/Main.java), utilizamos a fábrica para instanciar os veículos sem usar o operador `new` diretamente sobre as classes `Carro` ou `Moto`:
```java
Veiculo v1 = VeiculoFactory.criarVeiculo("CARRO");
v1.exibirDetalhes();

Veiculo v2 = VeiculoFactory.criarVeiculo("MOTO");
v2.exibirDetalhes();
```

---

## 🏭 Parte 2: Abstract Factory

### Produtos Abstratos (Interfaces)
- `Sedan`: Define `void exibirPortaMalas()`
- `Hatch`: Define `void exibirConsumo()`

### Produtos Concretos
* **Família Fiat**:
  - `FiatCronos` (implementa `Sedan`)
  - `FiatArgo` (implementa `Hatch`)
* **Família Volkswagen**:
  - `VolksVirtus` (implementa `Sedan`)
  - `VolksPolo` (implementa `Hatch`)

### Abstract Factory & Fábricas Concretas
A interface `MontadoraFactory` define a família de métodos de criação:
```java
public interface MontadoraFactory {
    Sedan criarSedan();
    Hatch criarHatch();
    SUV criarSUV(); // Adicionado na Parte 3
}
```
* `FiatFactory`: Instancia `FiatCronos`, `FiatArgo` e `FiatPulse`.
* `VolksFactory`: Instancia `VolksVirtus`, `VolksPolo` e `VolksTCross`.

---

## 🚘 Parte 3: O Desafio (Inclusão da Categoria SUV)

### O Problema do Mercado
O mercado automobilístico mudou e todas as montadoras passaram a demandar a fabricação de veículos da categoria **SUV**.

### Alterações Realizadas
1. **Nova Interface de Produto**: Criada a interface `SUV` contendo o método `void exibirTracao()`.
2. **Novos Produtos Concretos**:
   - `FiatPulse` (implementa `SUV` para a família Fiat).
   - `VolksTCross` (implementa `SUV` para a família Volkswagen).
3. **Atualização da Abstract Factory**: Adicionado o método `SUV criarSUV()` na interface `MontadoraFactory`.
4. **Atualização das Fábricas Concretas**: `FiatFactory` e `VolksFactory` foram alteradas para implementar `criarSUV()`.

---

## 💡 Análise da Parte 3 (Trade-offs e Princípio Aberto/Fechado - OCP)

> [!IMPORTANT]
> **Impacto Arquitetural da Inclusão do SUV no Abstract Factory:**
>
> Ao adicionar uma nova categoria de produto (`SUV`) em um sistema Abstract Factory existente:
> 
> 1. **Violação do Princípio do Aberto/Fechado (OCP) para a Hierarquia de Fábricas**:
>    - Para incluir o método `criarSUV()`, fomos obrigados a alterar a interface central `MontadoraFactory`.
>    - Consequentemente, **TODAS as fábricas concretas existentes** (`FiatFactory` e `VolksFactory`) precisaram ser modificadas e recompiladas para implementar o novo método.
> 
> 2. **Onde o Abstract Factory é Forte (OCP Mantido)**:
>    - Se o objetivo fosse adicionar uma **nova montadora** (ex: `ChevroletFactory` com `OnixPlus`, `Onix` e `Tracker`), nenhuma interface ou classe existente precisaria ser alterada. Bastaria criar a nova fábrica e seus produtos concretos.
>
> **Conclusão:** O padrão Abstract Factory facilita a adição de novas *famílias de produtos* (novas montadoras), mas torna dispendiosa a adição de novos *tipos de produtos* (novas categorias de carros) em famílias já existentes.

---

## 📊 Diagrama de Classes UML (PlantUML & Mermaid)

O arquivo original do diagrama de classes escrito em notação padrão UML 2.0 (PlantUML) encontra-se disponível no repositório: [diagrama_classes.puml](file:///c:/Users/guilh/Downloads/Atividade/diagrama_classes.puml).

### 1. Diagrama em Sintaxe PlantUML

```plantuml
@startuml Diagrama_de_Classes_UML

package "factorymethod" {
    interface Veiculo <<interface>> {
        + exibirDetalhes() : void
    }
    class Carro implements Veiculo {
        + exibirDetalhes() : void
    }
    class Moto implements Veiculo {
        + exibirDetalhes() : void
    }
    class VeiculoFactory {
        + criarVeiculo(tipo : String) : Veiculo {static}
    }
    VeiculoFactory ..> Veiculo : <<instancia>>
    VeiculoFactory ..> Carro : <<cria>>
    VeiculoFactory ..> Moto : <<cria>>
}

package "abstractfactory" {
    interface Sedan <<interface>> {
        + exibirPortaMalas() : void
    }
    interface Hatch <<interface>> {
        + exibirConsumo() : void
    }
    interface SUV <<interface>> {
        + exibirTracao() : void
    }

    class FiatCronos implements Sedan {
        + exibirPortaMalas() : void
    }
    class FiatArgo implements Hatch {
        + exibirConsumo() : void
    }
    class FiatPulse implements SUV {
        + exibirTracao() : void
    }

    class VolksVirtus implements Sedan {
        + exibirPortaMalas() : void
    }
    class VolksPolo implements Hatch {
        + exibirConsumo() : void
    }
    class VolksTCross implements SUV {
        + exibirTracao() : void
    }

    interface MontadoraFactory <<interface>> {
        + criarSedan() : Sedan
        + criarHatch() : Hatch
        + criarSUV() : SUV
    }

    class FiatFactory implements MontadoraFactory {
        + criarSedan() : Sedan
        + criarHatch() : Hatch
        + criarSUV() : SUV
    }

    class VolksFactory implements MontadoraFactory {
        + criarSedan() : Sedan
        + criarHatch() : Hatch
        + criarSUV() : SUV
    }

    FiatFactory ..> FiatCronos : <<cria>>
    FiatFactory ..> FiatArgo : <<cria>>
    FiatFactory ..> FiatPulse : <<cria>>

    VolksFactory ..> VolksVirtus : <<cria>>
    VolksFactory ..> VolksPolo : <<cria>>
    VolksFactory ..> VolksTCross : <<cria>>
}

@enduml
```

### 2. Renderização Visual Interativa (Mermaid para GitHub)

```mermaid
classDiagram
    %% PARTE 1: FACTORY METHOD
    class Veiculo {
        <<interface>>
        +exibirDetalhes() void
    }
    class Carro {
        +exibirDetalhes() void
    }
    class Moto {
        +exibirDetalhes() void
    }
    class VeiculoFactory {
        +criarVeiculo(tipo: String)$ Veiculo
    }

    Veiculo <|.. Carro
    Veiculo <|.. Moto
    VeiculoFactory ..> Veiculo : instancia
    VeiculoFactory ..> Carro : cria
    VeiculoFactory ..> Moto : cria

    %% PARTE 2 & 3: ABSTRACT FACTORY
    class Sedan {
        <<interface>>
        +exibirPortaMalas() void
    }
    class Hatch {
        <<interface>>
        +exibirConsumo() void
    }
    class SUV {
        <<interface>>
        +exibirTracao() void
    }

    class FiatCronos {
        +exibirPortaMalas() void
    }
    class FiatArgo {
        +exibirConsumo() void
    }
    class FiatPulse {
        +exibirTracao() void
    }

    class VolksVirtus {
        +exibirPortaMalas() void
    }
    class VolksPolo {
        +exibirConsumo() void
    }
    class VolksTCross {
        +exibirTracao() void
    }

    Sedan <|.. FiatCronos
    Hatch <|.. FiatArgo
    SUV <|.. FiatPulse

    Sedan <|.. VolksVirtus
    Hatch <|.. VolksPolo
    SUV <|.. VolksTCross

    class MontadoraFactory {
        <<interface>>
        +criarSedan() Sedan
        +criarHatch() Hatch
        +criarSUV() SUV
    }

    class FiatFactory {
        +criarSedan() Sedan
        +criarHatch() Hatch
        +criarSUV() SUV
    }

    class VolksFactory {
        +criarSedan() Sedan
        +criarHatch() Hatch
        +criarSUV() SUV
    }

    MontadoraFactory <|.. FiatFactory
    MontadoraFactory <|.. VolksFactory

    FiatFactory ..> FiatCronos : cria
    FiatFactory ..> FiatArgo : cria
    FiatFactory ..> FiatPulse : cria

    VolksFactory ..> VolksVirtus : cria
    VolksFactory ..> VolksPolo : cria
    VolksFactory ..> VolksTCross : cria
```

---

## 🛠️ Como Compilar e Executar

### Pré-requisitos
* Java Development Kit (JDK 11 ou superior instalado).

### Compilação do Projeto
No terminal do seu sistema operacional (na raiz da pasta do projeto), execute:

```bash
# Criar diretório bin (se não existir)
mkdir bin

# Compilar todos os arquivos fonte .java para o diretório bin
javac -encoding UTF-8 -d bin src/factorymethod/*.java src/abstractfactory/*.java src/gui/*.java src/Main.java
```

---

### 1. Execução com Interface Gráfica (Swing)

Para abrir a aplicação visual com abas interativas dos padrões de projeto:

```bash
java -cp bin gui.SwingApp
```

ou execute a classe principal (que abre o Swing automaticamente em sistemas com ambiente gráfico):

```bash
java -cp bin Main
```

---

### 2. Execução via Terminal (Console)

Caso deseje executar os testes estritamente no terminal:

```bash
java -cp bin Main
```

---

## 👥 Dupla de Alunos
* **Aluno 1**: Guilherme 
* **Aluno 2**: Integrante da Dupla

---
*Atividade desenvolvida para a disciplina de Padrões de Projeto / Engenharia de Software.*

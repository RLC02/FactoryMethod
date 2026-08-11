# 🚗 Atividade: Padrões Creational (Factory Method & Abstract Factory)

## 📌 Diagrama de Classes UML (Simples)

![Diagrama de Classes UML](diagrama_classes.png)

---

## 📁 Estrutura dos Pacotes

```text
src/
├── factorymethod/
│   ├── Veiculo.java (Interface)
│   ├── Carro.java
│   ├── Moto.java
│   └── VeiculoFactory.java
│
├── abstractfactory/
│   ├── Sedan.java (Interface)
│   ├── Hatch.java (Interface)
│   ├── SUV.java (Interface - Parte 3)
│   ├── FiatCronos.java / FiatArgo.java / FiatPulse.java
│   ├── VolksVirtus.java / VolksPolo.java / VolksTCross.java
│   ├── MontadoraFactory.java (Interface)
│   ├── FiatFactory.java
│   └── VolksFactory.java
│
└── Main.java
```

---

## 📝 Resumo das Partes

* **Parte 1 (Factory Method)**: Criação de `Carro` e `Moto` via `VeiculoFactory.criarVeiculo("CARRO" | "MOTO")` sem usar `new` diretamente no cliente.
* **Parte 2 (Abstract Factory)**: Famílias de carros Fiat (`FiatCronos`, `FiatArgo`) e Volks (`VolksVirtus`, `VolksPolo`) criadas via `FiatFactory` e `VolksFactory`.
* **Parte 3 (Desafio SUV)**: Adicionado o tipo `SUV` (`FiatPulse` e `VolksTCross`) e atualizada a interface `MontadoraFactory` (`criarSUV()`).
* **Conclusão OCP**: Adicionar um novo tipo de produto em Abstract Factory altera a fábrica abstrata e todas as fábricas concretas.

---

## 🛠️ Como Compilar e Executar

```bash
# Compilar
javac -encoding UTF-8 -d bin src/factorymethod/*.java src/abstractfactory/*.java src/gui/*.java src/Main.java

# Executar (Console)
java -cp bin Main

# Executar (Swing GUI)
java -cp bin gui.SwingApp
```

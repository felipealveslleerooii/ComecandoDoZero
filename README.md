# 🚗 Projeto de Aprendizagem: Simulador de Carros em Java

Bem-vindo ao meu primeiro repositório de estudos em Java! Este projeto foi desenvolvido para consolidar os fundamentos da **Programação Orientada a Objetos (POO)** e a estruturação limpa de sistemas na IDE.

Mais do que apenas fazer o código rodar, o foco aqui foi alcançar maturidade na organização do projeto, tratando erros visuais da IDE através de refatorações de arquitetura de pastas e cuidando da legibilidade da saída no console.

---

## 📂 Estrutura de Diretórios do Projeto

A arquitetura do projeto foi modularizada de forma estrita utilizando **Packages (Pacotes)** para separar as responsabilidades e manter o código limpo:

```text
ProjetoDeAprendizagem/
│
├── src/
│   ├── exemplos/             <-- Testes de lógica pura e laboratórios iniciais
│   │   ├── ExemploCondicional.java
│   │   ├── ExemploLoop.java
│   │   ├── ExemplosVariaveis.java
│   │   └── PrimeiroPrograma.java
│   │
│   └── modelo/               <-- Domínio das regras de negócio do sistema
│       ├── Carro.java        <-- Molde do Objeto (Atributos e Métodos)
│       └── Main.java         <-- Classe Orquestradora (Instanciação e Simulação)
```

---

## 🧠 Conceitos Práticos Aplicados

* **Modelagem de Objetos Transparentes:** Atributos públicos manipulados de forma estruturada linha por linha na inicialização.
* **Sobrecarga de Construtores:** Implementação de um construtor com argumentos obrigatórios em coexistência com um construtor explícito vazio (`public Carro() { }`), permitindo flexibilidade na instanciação.
* **Lógica Computacional de Proteção:** Funções `acelerar()` e `frear()` blindadas com estruturas condicionais para evitar comportamentos físicos impossíveis (velocidade acima da máxima permitida ou abaixo de zero).
* **Refatoração de Pacotes:** Alinhamento dos arquivos físicos com as diretivas `package modelo;`, o que saneou completamente a árvore de compilação do IntelliJ, zerando os alertas do editor.

---

## 🖥️ Demonstração da Execução no Terminal

O console foi projetado com quebras de linha (`\n`) e delimitadores visuais para atuar de forma limpa, simulando relatórios de telemetria industrial:

```text
=== INFORMAÇÕES DO CARRO ===
--------------------------------
Modelo: Corola
Velocidade Atual: 0.0 km/h
Velocidade Máxima: 250.0 km/h
Cor: Prata
Ano: 2014
Passageiros: 5

Modelo: Jetta
Velocidade Atual: 0.0 km/h
Velocidade Máxima: 225.0 km/h
Cor: Azul
Ano: 2023
Passageiros: 5

=== TESTANDO OS CARROS ===
Corola acelerou para 50.0 km/h.
Corola acelerou para 170.0 km/h.
Corola atingiu a VELOCIDADE MÁXIMA de 250.0 km/h!
----------------------------------------
Jetta acelerou para 120.0 km/h.
Jetta acelerou para 220.0 km/h.
Jetta atingiu a VELOCIDADE MÁXIMA de 225.0 km/h!
----------------------------------------
Corola freou para 170.0 km/h.
Corola parou completamente (0 km/h).
----------------------------------------
Jetta freou para 145.0 km/h.
Jetta parou completamente (0 km/h).
----------------------------------------

Process finished with exit code 0
```

---

## 📈 Próximos Passos de Evolução Técnica
- [ ] **Mecânica de Combustível:** Implementar um atributo de volumetria de tanque (consumo de litros a cada ciclo de aceleração) e rotina de abastecimento.
- [ ] **Encapsulamento Rígido:** Evoluir a proteção de variáveis usando modificadores `private` mapeados com métodos acessores `Getters` e `Setters`.
- [ ] **Interface Dinâmica:** Adicionar leitura do teclado via fluxo `java.util.Scanner` para criar um Menu interativo.

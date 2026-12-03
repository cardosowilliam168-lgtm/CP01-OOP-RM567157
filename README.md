# Academia: modelagem orientada a objetos em Java

Checkpoint 01 da disciplina **Object-Oriented Programming and Java Web Development** (FIAP, Sistemas de Informação, 2026).

O projeto modela o domínio de uma academia: alunos, planos, treinos e exercícios. O objetivo é praticar a criação de classes, atributos e associações entre objetos.

## Modelo de classes

```mermaid
classDiagram
    class Aluno {
        String nome
        String cpf
        String Matricula
        Plano plano01
    }
    class Plano {
        String nomePlano
        String duracao
        int valorMensal
    }
    class Treino {
        String codigoTreino
        String nomeTreino
        String objetivo
        Exercios ex01
    }
    class Exercios {
        String nome
        String series
        String numRep
        String carga
    }
    Aluno --> Plano : assina
    Treino --> Exercios : contém
```

## Como executar

**IntelliJ IDEA:** abra a pasta do repositório, marque `src` como *Sources Root* (se o IntelliJ não fizer isso sozinho) e rode a classe `Main`.

**Terminal (Java 17 ou superior):**

```bash
javac -d out src/*.java
java -cp out Main
```

Saída esperada:

```text
Nome: Fernando
Plano de Treino: Musculacao e Massa muscular
Nome de treino: Sprint
Num de series: 3
```

## Conceitos praticados

- Classes e objetos
- Atributos de tipos primitivos e de referência
- Associação entre classes (um aluno tem um plano, um treino tem um exercício)

## Autor

**William Cardoso**, RM 567157 · [Portfólio](https://cardosowilliam168-lgtm.github.io/portfolio/)

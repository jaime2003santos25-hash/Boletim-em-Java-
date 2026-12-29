# Boletim em Java

Exercício de programação orientada a objetos em Java que modela um aluno e seu boletim de notas.

## O que o projeto faz

- Representa um aluno com seus dados e notas na classe `Aluno`.
- Executa um exemplo de uso a partir da classe `Main`.
- Serve como prática de classes, atributos, métodos e encapsulamento.

## Estrutura

```text
src/
├── Aluno.java   # modelo do aluno e das notas
└── Main.java    # ponto de entrada do programa
```

## Como executar

Com o JDK instalado, na raiz do projeto:

```bash
javac src/*.java
java -cp src Main
```

## Teste manual

Sem dependências externas, compile e rode as verificações da classe `Aluno`:

```bash
javac -d out src/Aluno.java tests/AlunoTest.java
java -cp out AlunoTest
```

O teste cobre cálculo de média, aprovação/reprovação e rejeição de nota fora do intervalo de 0 a 10.

## Autor

Jayme Santos — estudante de Gestão em TI, praticando Java e orientação a objetos.

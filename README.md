# Chain of Responsibility - Testes de Basquete

Este projeto implementa o padrão de design **Chain of Responsibility** aplicado ao contexto de avaliação de testes em basquete.

## Contexto

Em um time de basquete profissional, diferentes tipos de testes precisam ser aprovados por avaliadores de diferentes níveis hierárquicos:

- **Assistente**: Aprova testes de resistência física
- **Preparador Físico**: Aprova testes de fundamentos técnicos
- **Técnico Auxiliar**: Aprova testes táticos
- **Técnico Principal**: Aprova testes em situação de jogo

Alguns testes (como testes psicológicos) não têm aprovador designado e ficam sem aprovação.

## Estrutura do Projeto

```
src/
├── main/java/padroescomportamentais/chainofresponsibility/
│   ├── TipoTeste.java                      # Interface para tipos de teste
│   ├── TipoTesteResistencia.java           # Teste de resistência física
│   ├── TipoTesteFundamentos.java           # Teste de fundamentos
│   ├── TipoTesteTatico.java                # Teste tático
│   ├── TipoTesteJogo.java                  # Teste em situação de jogo
│   ├── TipoTestePsicologico.java           # Teste psicológico (sem aprovador)
│   ├── TesteJogador.java                   # Classe que representa um teste
│   ├── Avaliador.java                      # Classe abstrata base para avaliadores
│   ├── AvaliadorAssistente.java            # Avaliador de nível 1
│   ├── AvaliadorPreparadorFisico.java      # Avaliador de nível 2
│   ├── AvaliadorTecnicoAuxiliar.java       # Avaliador de nível 3
│   └── AvaliadorTecnicoPrincipal.java      # Avaliador de nível 4
└── test/java/padroescomportamentais/chainofresponsibility/
    └── TesteJogadorTest.java               # Testes unitários
```

## Padrão Chain of Responsibility

O padrão Chain of Responsibility permite que uma requisição seja passada ao longo de uma cadeia de handlers (manipuladores). Cada handler decide se processa a requisição ou a passa para o próximo handler na cadeia.

### Componentes:

1. **Handler (Avaliador)**: Classe abstrata que define a interface para processar requisições e mantém referência para o próximo handler
2. **ConcreteHandlers (AvaliadorAssistente, AvaliadorPreparadorFisico, etc.)**: Implementações concretas que processam tipos específicos de requisições
3. **Request (TesteJogador)**: Objeto que encapsula a requisição a ser processada

## Como Compilar e Executar

### Pré-requisitos
- Java 11 ou superior
- Maven 3.6+

### Compilar o projeto
```bash
mvn clean compile
```

### Executar os testes
```bash
mvn test
```

### Gerar o JAR
```bash
mvn package
```

## Exemplo de Uso

```java
// Criar a cadeia de avaliadores
AvaliadorTecnicoPrincipal tecnicoPrincipal = new AvaliadorTecnicoPrincipal(null);
AvaliadorTecnicoAuxiliar tecnicoAuxiliar = new AvaliadorTecnicoAuxiliar(tecnicoPrincipal);
AvaliadorPreparadorFisico preparadorFisico = new AvaliadorPreparadorFisico(tecnicoAuxiliar);
AvaliadorAssistente assistente = new AvaliadorAssistente(preparadorFisico);

// Criar um teste e obter o aprovador
TesteJogador teste = new TesteJogador(TipoTesteFundamentos.getTipoTesteFundamentos());
String aprovador = assistente.aprovarTeste(teste);
// Resultado: "Preparador Fisico"
```
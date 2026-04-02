# 🎲 D&D Status Roller - Simulador de Testes

Este é o primeiro mini-projeto do meu laboratório de Java, focado na consolidação dos Fundamentos da Linguagem.

## 📖 Sobre o Projeto

O programa simula uma sessão de testes de atributos baseada em regras de RPG (Dungeons & Dragons). Ao iniciar, o sistema gera os atributos básicos (simulando a rolagem de 3d6) e calcula os modificadores de 6 status principais do personagem.

Em seguida, o usuário entra em um "Game Loop" contínuo, onde pode escolher qual atributo deseja testar. O sistema rola um D20 virtual, soma o modificador correspondente e verifica se a ação foi um sucesso (resultado >= 15). O simulador permite infinitos testes e **só é encerrado quando o usuário escolhe explicitamente a opção de sair.**

## 🛠️ Conceitos Aplicados

Neste projeto, consolidei os seguintes fundamentos do Java:

- Variáveis e Tipos Primitivos: Manipulação de números inteiros (`int`) para rolagens, base de status e modificadores.

- Estruturas de Decisão: `if / else`: Para avaliar o sucesso ou falha da rolagem contra a Classe de Dificuldade (CD 15).

    - `switch / case`: Utilizado como barreira de validação para processar com segurança a escolha do menu do usuário.

- Laços de Repetição: `while (true)`: Aplicado para manter o laço principal de execução do jogo rodando infinitamente até a ordem de parada.

    - `for` e `for-each`: Utilizados para popular os arrays com rolagens aleatórias e exibir os status no terminal.

- Arrays (1D e 2D): Arrays simples (`String[]`) para armazenar os nomes dos atributos e arrays multidimensionais (`int[][]`) para armazenar os status de forma estruturada, vinculando o valor base e o modificador na mesma matriz.

- Controle de Fluxo (`continue` e `break`): Aplicados para gerenciar o loop, ignorando entradas inválidas (resetando o laço) ou permitindo o fluxo seguro do código.

## ⚠️ Disclaimer e Decisões de Arquitetura

Como o objetivo deste repositório é demonstrar o aprendizado gradativo, algumas decisões foram tomadas conscientemente para focar nos conceitos do Módulo 1:

1. Trade-offs e Ferramentas não utilizadas:

    - `do-while`: O fluxo do jogo se adaptou melhor a um `while` com condição de validação de entrada no início do bloco.

2. Conceitos adiantados (Fora do Módulo):

    - Embora o foco seja estritamente "Fundamentos", utilizei as classes `Scanner` (para entrada de dados) e `java.util.Random` (para a geração dos dados de RPG). Essas bibliotecas foram estritamente necessárias para criar a interatividade proposta pelo escopo do projeto, e seus usos foram isolados do restante da lógica.

## 🚀 Como Executar

1. Clone o repositório:
```
git clone https://github.com/SeuUsuario/java-learning-journey.git
```

2. Navegue até a pasta do projeto:
```
cd java-learning-journey/01-fundamentos
```

3. Compile o arquivo Java:
```
javac App.java
```

4. Execute a aplicação no terminal:
```
java App
```
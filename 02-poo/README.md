# 🏙️ Simulador de Vida CLI

Este é o segundo mini-projeto do meu laboratório de Java, focado na aplicação prática e arquitetural de **Orientação a Objetos (POO)**.

## 📖 Sobre o Projeto

O "Simulador de Vida" é um jogo de sobrevivência em linha de comando (CLI). Você controla "João", um cidadão que precisa equilibrar **Energia, Fome e Dinheiro**. O jogo possui um sistema de passagem de tempo, trabalho que consome energia, um mercado para comprar comida, e um sistema bancário completo com taxas de manutenção e proteção contra assaltos aleatórios.

O objetivo não é apenas o jogo em si, mas como o código foi estruturado "por baixo dos panos", fugindo de um único arquivo monolítico e dividindo responsabilidades em múltiplos objetos interconectados.

## 🏗️ Arquitetura e Padrões

O projeto foi dividido em pacotes (`packages`) para separar as responsabilidades do sistema:

- `model`: Contém as entidades do mundo real (`Hero, Banco, Comida`).

- `core`: Contém as lógicas de negócio invisíveis e globais do jogo (`Regras, Tempo`).

- `ui`: Isola toda a interação de tela e teclado do usuário (`Menu`).

- `util`: Ferramentas auxiliares genéricas (`Aleatorio`).

## 🛠️ Conceitos de POO Aplicados

Neste projeto, apliquei fortemente os conceitos do Módulo 2 do DevDojo:

- **Classes, Objetos e Métodos:** Modelagem do mundo real em entidades (Ex: O método `trabalhar()` dentro de `Hero` altera seu próprio estado).

- **Associação de Objetos:** A classe `Hero` não possui os dados bancários soltos; ela possui um objeto da classe `Banco` (`private Banco banco;`), demonstrando um relacionamento "Tem-Um".

- **Modificadores de Acesso (Encapsulamento):** Todos os atributos sensíveis (como `saldo` e `carteira`) são `private`. Eles só podem ser alterados através de métodos com regras de negócio (como `ajustarCarteira` e `depositar`), impedindo saldos negativos acidentais.

- **Construtores:** Utilização do construtor customizado na classe `Hero` para garantir que o personagem nasça com nome, atributos iniciais e uma conta bancária vinculada.

- **Blocos de Inicialização:** Uso de blocos de inicialização de instância (`{ ... }`) para definir valores padrão, como o `salario` do herói e as `taxaSaque` e `taxaManutencao` do banco, antes mesmo do construtor ser chamado.

- **Atributos e Métodos Estáticos (`static`):** Utilizados para dados globais que pertencem à classe e não ao objeto (ex: `Tempo.dia`, taxas do banco).
  - Utilizados para criar referências globais (`Regras.hero`) para que o sistema valide as condições de Game Over.

- **Passagem de Parâmetros e Varargs:** O método `comer(Comida... prato)` utiliza Varargs para receber múltiplos objetos do tipo `Comida` simultaneamente, simulando um "carrinho de compras" (a bandeja da padaria).

## 🚀 Como Executar

1. Clone o repositório:

```
git clone https://github.com/SeuUsuario/java-learning-journey.git
```

2. Navegue até a pasta do projeto:

```
cd java-learning-journey/02-poo
```

3. Compile o arquivo Java:

```
javac App.java
```

4. Execute a aplicação no terminal:

```
java App
```

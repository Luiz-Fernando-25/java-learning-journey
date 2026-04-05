package ui;

import core.Regras;
import core.Tempo;
import java.util.Scanner;
import model.Comida;
import model.Hero;

public class Menu {

  public static Hero hero;
  private static Scanner input = new Scanner(System.in);
  private static boolean isRun;

  public static void imprimirTelaInicial() {
    limparTela();
    System.out.println("=================================================");
    System.out.println("-- BEM-VINDO AO SIMULADOR DE VIDA CLI --");
    System.out.println("=================================================");
    System.out.println(
      "Você está assumindo o controle de João, um cidadão tentando sobreviver na cidade."
    );
    System.out.println(
      "Para não perder o jogo, você precisa equilibrar quatro pilares:"
    );
    System.out.println("ENERGIA E TRABALHO:");
    System.out.println("- Fazer um \"Bico\" rende um valor fixo de R$ 10,00.");
    System.out.println(
      "- O trabalho exige esforço! O custo de Energia varia entre 10 e 50 pontos por turno."
    );
    System.out.println(
      "- Atenção: Você só tem permissão para trabalhar se sua Energia atual for maior ou igual a 50"
    );
    System.out.println("FOME E SAÚDE (RISCO DE GAME OVER!):");
    System.out.println(
      "- Ao \"Dormir/Passar o Dia\", toda a sua Energia é restaurada, mas sua FOME aumenta (proporcional à energia que faltava)."
    );
    System.out.println("- Se a Fome passar de 100... É GAME OVER.");
    System.out.println(
      "- Comer custa R$ 10,00 da sua CARTEIRA e reduz a fome em 50 pontos."
    );
    System.out.println("A CARTEIRA E O PERIGO DAS RUAS:");
    System.out.println("- Todo dinheiro do seu trabalho vai para o bolso.");
    System.out.println(
      "- A cidade é perigosa. Quanto mais dinheiro você carregar na carteira, maior a chance de ser assaltado ao passar o dia!"
    );
    System.out.println("O BANCO (SEU PORTO SEGURO):");
    System.out.println("- O dinheiro no banco está 100% seguro contra roubos.");
    System.out.println(
      "- Você não pode usar o cartão do banco para comprar comida. (A padaria só aceita dinheiro físico!)"
    );
    System.out.println(
      "- Taxa Semanal: A cada 7 dias de jogo, o banco cobra R$ 10,00 de manutenção automática. (RISCO DE GAME OVER! - Se o saldo do banco for negatico... É GAME OVER.)"
    );
    System.out.println(
      "- Taxa de Saque: Cada saque tem um custo de 5% sobre o valor sacado."
    );
    System.out.println();
    System.out.println("-------------------------------------------------");
    System.out.println("[1] Estou pronto! Iniciar a simulação.");
    System.out.println("[0] Sair do Jogo.");
    System.out.println();
    System.out.println("=================================================");
    System.out.println("Escolha uma opção:");
  }

  public static void imprimirMenu() {
    limparTela();
    System.out.println("=================================================");
    System.out.println(
      "-- SIMULADOR DE VIDA CLI - DIA " + Tempo.getDia() + " --"
    );
    System.out.println("=================================================");
    System.out.println("STATUS ATUAL: (Heroi: " + hero.getNome() + ")");
    System.out.println("Energia:    |" + hero.getEnergia() + " / 100");
    System.out.println("Fome:       |" + hero.getFome() + " / 100");
    System.out.println("Carteira:   |R$ " + hero.getCarteira());
    System.out.println("Banco:      |R$ " + hero.getBanco().getSaldo());
    System.out.println();
    System.out.println("-------------------------------------------------");
    System.out.println();
    System.out.println(
      "[1] - Fazer um Bico (Gasta Energia, Ganha R$) - gasta 10 a 50 de energia"
    );
    System.out.println("[2] - Ir ao Mercado / Comer (Gasta R$, Reduz Fome)");
    System.out.println("[3] - Acessar Caixa Eletrônico (Depositar/Sacar)");
    System.out.println("[4] - Dormir / Passar o Dia (Recupera Energia)");
    System.out.println("[0] - Desistir e Sair do Jogo");
    System.out.println();
    System.out.println("=================================================");
    System.out.println("Escolha uma opção: ");
  }

  public static void limparTela() {
    System.out.println("\033[H\033[2J");
    System.out.flush();
  }

  public static void imprimirMenuBanco() {
    limparTela();
    System.out.println("=================================================");
    System.out.println(
      "-- CAIXA ELETRÔNICO - BANCO CENTRAL - DIA " + Tempo.getDia() + " --"
    );
    System.out.println("=================================================");
    System.out.println("TITULAR:            " + hero.getNome());
    System.out.println("SALDO BANCÁRIO:    |" + hero.getBanco().getSaldo());
    System.out.println("DINHEIRO FÍSICO:   |" + hero.getCarteira());
    System.out.println();
    System.out.println();
    System.out.println("[1] - Depositar Dinheiro (Da Carteira para o Banco)");
    System.out.println("[2] - Sacar Dinheiro (Do Banco para a Carteira)");
    System.out.println("[0] - Voltar para o Menu Principal");
    System.out.println();
    System.out.println("=================================================");
    System.out.println("Escolha uma opção: ");
  }

  public static void imprimirMenuPadaria(Comida[] bandeja) {
    limparTela();
    System.out.println("=================================================");
    System.out.println("-- PADARIA DO SEU ZÉ - MENU DE COMPRAS --");
    System.out.println("=================================================");
    System.out.println();
    System.out.println("FOME ATUAL:       " + hero.getFome() + " / 100");
    System.out.println("CARTEIRA:         R$ " + hero.getCarteira());
    System.out.println("-------------------------------------------------");
    System.out.println("[1] - Café Preto     (R$ 3,00  | -15 Fome)");
    System.out.println("[2] - Pão Francês    (R$ 5,00  | -20 Fome)");
    System.out.println("[3] - Pedaço de Bolo (R$ 15,00 | -50 Fome)");
    System.out.println();
    System.out.println("-------------------------------------------------");
    imprimirBandeja(bandeja);
    System.out.println("-------------------------------------------------");
    System.out.println();
    System.out.println("[9] - FINALIZAR COMPRA E COMER");
    System.out.println("[0] - Cancelar e Voltar para a Rua");
    System.out.println();
    System.out.println("=================================================");
    System.out.println("Escolha uma opção: ");
  }

  public static void imprimirBandeja(Comida... prato) {
    double soma = 0;
    System.out.println("CARRINHO DE COMPRAS");
    System.out.println();
    for (Comida comida : prato) {
      if (comida != null) {
        System.out.println(comida.getNome());
        soma += comida.getPreco();
      }
    }
    System.out.println("TOTAL A PAGAR: R$ " + soma);
  }

  public static void imprimirGameOver() {
    limparTela();
    System.out.println();
    System.out.println("=================================================");
    System.out.println("Infelizmente vôce perder o jogo!");
    System.out.println("=================================================");
    Menu.isRun = false;
  }

  public static void menuBanco() {
    String escolha;
    double valor;
    Menu.imprimirMenuBanco();
    escolha = input.nextLine();
    switch (escolha) {
      case "1":
        System.out.println("Quanto vc quer depositar?");
        valor = input.nextDouble();
        hero.depositar(valor);
        break;
      case "2":
        System.out.println("Quanto vc quer sacar?");
        valor = input.nextDouble();
        hero.sacar(valor);
        break;
      case "0":
        break;
      default:
        break;
    }
  }

  private static void menuComida() {
    Comida[] comidas = new Comida[3];
    Comida[] bandeja = new Comida[5];
    int indice = 0;
    boolean isPadariaAberta = true;

    comidas[0] = new Comida();
    comidas[0].setNome("Café Preto");
    comidas[0].setPreco(3.00);
    comidas[0].setValorNutricional(15);

    comidas[1] = new Comida();
    comidas[1].setNome("Pão Francês");
    comidas[1].setPreco(5.00);
    comidas[1].setValorNutricional(20);

    comidas[2] = new Comida();
    comidas[2].setNome("Pedaço de Bolo");
    comidas[2].setPreco(15.00);
    comidas[2].setValorNutricional(50);

    String escolha;

    while (isPadariaAberta) {
      imprimirMenuPadaria(bandeja);
      escolha = input.nextLine();
      switch (escolha) {
        case "1":
          bandeja[indice] = comidas[0];
          indice += (indice < 4) ? 1 : 0;
          break;
        case "2":
          bandeja[indice] = comidas[1];
          indice += (indice < 4) ? 1 : 0;
          break;
        case "3":
          bandeja[indice] = comidas[2];
          indice += (indice < 4) ? 1 : 0;
          break;
        case "9":
          if (!hero.comer(bandeja)) {
            System.out.println("Você não tem dinheiro sulficiente!");
          } else {
            isPadariaAberta = false;
          }
          for (int i = indice; i >= 0; i--) {
            bandeja[i] = null;
          }
          indice = 0;
          break;
        case "0":
          isPadariaAberta = false;
          break;
        default:
          break;
      }
    }
  }

  public static void runGame(boolean isRun) {
    Menu.isRun = isRun;
    String escolha;
    imprimirTelaInicial();
    escolha = input.nextLine();
    switch (escolha) {
      case "1":
        break;
      case "0":
        Menu.isRun = false;
        break;
      default:
        break;
    }

    while (Menu.isRun) {
      Menu.imprimirMenu();
      escolha = input.nextLine();

      switch (escolha) {
        case "1":
          hero.trabalhar();
          break;
        case "2":
          menuComida();
          break;
        case "3":
          Menu.menuBanco();
          break;
        case "4":
          hero.dormir();
          Regras.isRoubo();
          break;
        case "0":
          Menu.isRun = false;
          continue;
        default:
          break;
      }
      if (Regras.isGameOver()) {
        Menu.isRun = false;
        imprimirGameOver();
      }
    }
    input.close();
  }
}

package core;

import model.Hero;
import util.Aleatorio;

public class Regras {

  public static Hero hero;

  public static boolean isGameOver() {
    boolean saida = false;
    saida = hero.getFome() > 100 || hero.getBanco().getSaldo() < 0;
    return saida;
  }

  public static void isRoubo() {
    double chanceDeRoubo = 0;
    if (hero.getCarteira() > 50) {
      chanceDeRoubo = hero.getCarteira() - 50;
      if (Aleatorio.setRolar(100) <= chanceDeRoubo) hero.setCarteira(0);
    }
  }
}

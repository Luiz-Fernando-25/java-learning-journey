package util;

import java.util.Random;

public class Aleatorio {

  private static Random rolar = new Random();

  public static int setRolar(int num) {
    return rolar.nextInt(num) + 1;
  }
}

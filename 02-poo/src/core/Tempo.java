package core;

import model.Hero;

public class Tempo {

  private static int tempo = 1;
  private static int dia = 1;
  public static Hero hero;

  public static void passarTempo() {
    setDia(dia + tempo);
    if (dia % 7 == 0) {
      passarSemana();
    }
  }

  public static void passarSemana() {
    hero.getBanco().manutencao();
  }

  public static int getTempo() {
    return tempo;
  }

  public static void setTempo(int tempo) {
    Tempo.tempo = tempo;
  }

  public static int getDia() {
    return dia;
  }

  public static void setDia(int dia) {
    Tempo.dia = dia;
  }
}

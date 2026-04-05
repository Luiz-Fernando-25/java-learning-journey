package model;

import core.Tempo;
import util.Aleatorio;

public class Hero {

  private String nome;
  private double carteira;
  private int fome;
  private int energia;
  private Banco banco;
  private double salario;

  {
    salario = 10;
  }

  public Hero(
    String nome,
    double carteira,
    int fome,
    int energia,
    Banco banco
  ) {
    this.nome = nome;
    this.carteira = carteira;
    this.fome = fome;
    this.energia = energia;
    this.banco = banco;
  }

  public boolean ajustarCarteira(double valor) {
    if ((this.carteira + valor) < 0) return false;
    this.carteira += valor;
    return true;
  }

  public void trabalhar() {
    if (energia < 50) return;
    ajustarCarteira(salario);
    energia -= Aleatorio.setRolar(5) * 10;
  }

  public boolean comer(Comida... prato) {
    double totalCusto = 0;
    int totalNutricional = 0;
    for (Comida comida : prato) {
      if (comida != null) {
        totalCusto += comida.getPreco();
        totalNutricional += comida.getValorNutricional();
      }
    }
    if (!ajustarCarteira(-totalCusto)) return false;
    fome -= totalNutricional;
    if (fome < 0) fome = 0;
    return true;
  }

  /*  public void comer() {
    if (ajustarCarteira((-10))) fome -= 50;
    if (fome < 0) fome = 0;
  } */

  public void dormir() {
    Tempo.passarTempo();
    int descanso = 100 - energia;
    energia += descanso;
    fome += descanso;
  }

  public void depositar(double valor) {
    if (!ajustarCarteira((-valor))) return;
    this.banco.ajusteSaldo(valor);
  }

  public void sacar(double valor) {
    if (!this.banco.ajusteSaldo((-valor), Banco.getTaxaSaque())) return;
    this.ajustarCarteira(valor);
  }

  public String getNome() {
    return nome;
  }

  public void setNome(String nome) {
    this.nome = nome;
  }

  public double getCarteira() {
    return carteira;
  }

  public void setCarteira(double carteira) {
    this.carteira = carteira;
  }

  public int getFome() {
    return fome;
  }

  public void setFome(int fome) {
    this.fome = fome;
  }

  public int getEnergia() {
    return energia;
  }

  public void setEnergia(int energia) {
    this.energia = energia;
  }

  public Banco getBanco() {
    return banco;
  }

  public void setBanco(Banco banco) {
    this.banco = banco;
  }
}

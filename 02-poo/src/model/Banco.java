package model;

public class Banco {

  private double saldo;
  private static double taxaSaque;
  private static double taxaManutencao;

  {
    taxaSaque = 0.05;
    taxaManutencao = 10;
  }

  public boolean ajusteSaldo(double valor) {
    if ((this.saldo + valor) < 0) return false;
    this.saldo += valor;
    return true;
  }

  public boolean ajusteSaldo(double valor, double taxa) {
    if (this.saldo + (valor - taxa) < 0) return false;
    this.saldo += valor - (-valor * taxa);
    return true;
  }

  public void manutencao() {
    this.saldo -= taxaManutencao;
  }

  public double getSaldo() {
    return saldo;
  }

  public void setSaldo(double saldo) {
    this.saldo = saldo;
  }

  public static double getTaxaSaque() {
    return taxaSaque;
  }

  public static void setTaxaSaque(double taxaSaque) {
    Banco.taxaSaque = taxaSaque;
  }

  public static double getTaxaManutencao() {
    return taxaManutencao;
  }

  public static void setTaxaManutencao(double taxaManutencao) {
    Banco.taxaManutencao = taxaManutencao;
  }
}

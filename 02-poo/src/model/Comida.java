package model;

public class Comida {

  private String nome;
  private double preco;
  private int valorNutricional;

  public String getNome() {
    return nome;
  }

  public void setNome(String nome) {
    this.nome = nome;
  }

  public double getPreco() {
    return preco;
  }

  public void setPreco(double preco) {
    this.preco = preco;
  }

  public int getValorNutricional() {
    return valorNutricional;
  }

  public void setValorNutricional(int valorNutricional) {
    this.valorNutricional = valorNutricional;
  }
}

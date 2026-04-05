import core.Regras;
import core.Tempo;
import model.Banco;
import model.Hero;
import ui.Menu;

public class App {

  public static void main(String[] args) throws Exception {
    Banco banco = new Banco();
    Hero hero = new Hero("João", 0, 0, 100, banco);
    hero.getBanco().setSaldo(0);

    Tempo.hero = hero;
    Regras.hero = hero;

    Menu.hero = hero;

    Menu.runGame(true);
  }
}

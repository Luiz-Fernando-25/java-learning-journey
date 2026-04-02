import java.util.Random;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Random dado = new Random(); 
        Scanner scan = new Scanner(System.in);

        
        String[] atributosNome = { "STR", "DEX", "CON", "INT", "SAB", "CAR" };
        int[][] atributosValor = new int[6][2];
        
        //Definição dos atributos e modificadores
        for (int[] arrBase : atributosValor) {
            arrBase[0] = 0;
            for (int i = 0; i < 3; i++) {
                arrBase[0] += (dado.nextInt(6) + 1);
            }
            arrBase[1] = (arrBase[0] / 2) - 5;            
        }

        System.out.println("João é um guerreiro e seus status são:");
        for (int i = 0; i < atributosNome.length; i++) {
            System.out.print(atributosNome[i] + ": ");
            System.out.println(atributosValor[i][0] + " mod: " + atributosValor[i][1]);
            
        }

        String escolha;
        boolean isRun = true;
        int rolagemDado;
        int atributoTeste;

        int atributoEscolido = 0;
        while (isRun) {
            System.out.println("\nQual atributo você quer testar?");
            System.out.println("Digite um número de 1 a 6 para escolher o  atributo a ser testado.");
            System.out.println("1: STR, 2: DEX, 3: CON, 4: INT, 5: SAB, 6: CAR");
            System.out.println("Digite o valor 0 para encerrar o programa.");

            escolha = scan.nextLine();

            //Verificação se é um numero valido
            switch (escolha) {
                case "0":
                    isRun = false;
                    continue;
                case "1", "2", "3", "4", "5", "6":
                    break;
                default:
                    System.out.println("Digite um número válido");
                    continue;
                }

            atributoEscolido = Integer.parseInt(escolha) - 1;
            rolagemDado = (dado.nextInt(20)+1);
            atributoTeste = rolagemDado + atributosValor[atributoEscolido][1];
            
            System.out.println("\nVocê escolheu "+ atributosNome[atributoEscolido]);
            System.out.println("Você rolou " + rolagemDado + " + " + atributosValor[atributoEscolido][1] + " = " + atributoTeste + "\n");
            
            if (atributoTeste >= 15) {
                System.out.println("O teste alvo era CD 15, parabéns, João passou no teste de " + atributosNome[atributoEscolido]);
            } else {
                System.out.println("O teste alvo era CD 15, infelizmente João não passou no teste de " + atributosNome[atributoEscolido]);
            }
        }
        scan.close();
    }
}


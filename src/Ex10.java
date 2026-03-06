// Jogo de Adivinhação Enunciado

import java.util.Scanner;
import java.util.Random;

public class Ex10 {
    static void main() {
        Scanner scan = new Scanner(System.in);

        System.out.println("=================Jogo de Adivinhação Enunciado=================");

        Random rand = new Random();
        int numR = rand.nextInt(100);

        int chute;
        int tentativas = 0;

        do {
            System.out.println("\nDigite o numero que deseja: ");
            chute = scan.nextInt();
            tentativas++;

            if (chute > numR) {
                System.out.println("\nO numero digitado é menor que o escondido! ");
                System.out.println("Tentativa: " + tentativas);
            } else if (chute < numR) {
                System.out.println("\nO numero digitado é maior que o escondido! ");
                System.out.println("\nTentativa: " + tentativas);
            } else {
                System.out.println("Digite um numero real! ");
                System.out.println("Tentativa: " + tentativas);
            }
        } while (chute != numR);
    }
}

// Contagem de Palavras Enunciado

import java.util.Scanner;

public class Ex12 {
    static void main() {
        Scanner scan = new Scanner(System.in);

        System.out.println("=================Contagem de Palavras=================");

        System.out.println("Digite uma frase qualquer: ");
        String frase = scan.nextLine();

        String[] quantP = frase.trim().split(" ");

        int quantidade = 0;

        for (int i = 0; i < quantP.length; i++) {
            if (!quantP[i].isEmpty()) {
                quantidade++;
            }
        }

        System.out.println("A frase contém " + quantidade + " palavras.");
    }
}

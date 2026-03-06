// Sequência Numérica Personalizada Enunciado

import java.util.Scanner;

public class Ex11 {
    static void main() {
        Scanner scan = new Scanner(System.in);

        System.out.println("=================Sequência Numérica Personalizada=================");

        System.out.print("Digite o valor inicial: ");
        int valor = scan.nextInt();

        System.out.print("Digite o incremento: ");
        int incremento = scan.nextInt();

        System.out.println("\n--- Sequência Gerada ---");

        while (valor <= 100) {
            System.out.print(valor);

            valor += incremento;

            if (valor <= 100) {
                System.out.print(", ");
            }
        }
    }
}

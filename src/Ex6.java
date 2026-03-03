// Verificador de Ano Bissexto Enunciado
import java.util.Scanner;

public class Ex6 {
    static void main() {
        Scanner scan = new Scanner(System.in);

        System.out.println("Digite o dia do seu nascimento: ");
        int anoAtual = scan.nextInt();

        int anoBi = (anoAtual % 4);

        // Ano Bissexto
        if (anoBi == 0) {
            System.out.println(anoAtual + " é um ano Bissexto!");

        } else {
            System.out.println(anoAtual + " não é ano Bissexto!");
        }
    }
}

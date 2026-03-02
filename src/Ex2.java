// Calculadora de Média de Notas Enunciado
import java.util.Scanner;
public class Ex2 {
    static void main() {
        Scanner scan = new Scanner(System.in);

        System.out.print("Digite a sua 1º bimestral:");
        float nota = scan.nextFloat();

        System.out.print("Digite a sua 2º bimestral:");
        float nota2 = scan.nextFloat();

        System.out.print("Digite a sua 3º bimestral:");
        float nota3 = scan.nextFloat();

        System.out.print("Digite a sua 4º bimestral:");
        float nota4 = scan.nextFloat();

        double media = (nota + nota2 + nota3 + nota4) / 4;

        if (media >= 7) {
            System.out.println("Parabens você foi aprovado!");
        } else if (media >= 5 && media <= 6.9) {
            System.out.println("Infelizmente você está de recuperação!");
        } else {
            System.out.println("Você foi reprovado!");
        }

        System.out.println("Sua média é " + media + "!");
    }
}

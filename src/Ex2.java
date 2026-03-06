// Calculadora de Média de Notas Enunciado
import java.util.Scanner;
public class Ex2 {
    static void main() {
        System.out.println("=================Calc. de Média de Notas=================");

        Scanner scan = new Scanner(System.in);

        System.out.print("Digite a sua 1º nota bimestral:");
        double nota = scan.nextDouble();

        System.out.print("Digite a sua 2º nota bimestral:");
        double nota2 = scan.nextDouble();

        System.out.print("Digite a sua 3º nota bimestral:");
        double nota3 = scan.nextDouble();

        System.out.print("Digite a sua 4º nota bimestral:");
        double nota4 = scan.nextDouble();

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

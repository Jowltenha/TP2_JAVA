// Calculadora de Idade em Dias Enunciado
import java.util.Scanner;
public class Ex4 {
    static void main() {
        Scanner scan = new Scanner(System.in);

        System.out.println("Calculadora de Idade em Dias");

        System.out.println("Digite o dia do seu nascimento");
        int diaDNasc = scan.nextInt();

        System.out.println("Digite o mês do seu nascimento");
        int mesDNasc = scan.nextInt();

        System.out.println("Digite o ano do seu nascimento");
        int anoDNasc = scan.nextInt();

        System.out.println("A data que você nasceu é: " + diaDNasc + " / " + mesDNasc + " / " + anoDNasc);
    }
}

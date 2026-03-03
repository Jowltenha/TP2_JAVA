// Calculadora de Idade em Dias Enunciado
import java.util.Scanner;
import java.time.LocalDate;

public class Ex4 {
    static void main() {
        Scanner scan = new Scanner(System.in);

        System.out.println("=================Calculadora de Idade em Dias==================");

        System.out.println("Digite o dia do seu nascimento: ");
        int diaDNasc = scan.nextInt();

        System.out.println("Digite o mês do seu nascimento: ");
        int mesDNasc = scan.nextInt();

        System.out.println("Digite o ano do seu nascimento: ");
        int anoDNasc = scan.nextInt();

        System.out.println("A data que você nasceu é: " + diaDNasc + " / " + mesDNasc + " / " + anoDNasc);

        // DIA ATUAL
        LocalDate hoje = LocalDate.now();
        System.out.println("Data atual: " + hoje);

        int anoA = hoje.getYear();
        int mesA = hoje.getMonthValue();
        int diaA = hoje.getDayOfMonth();

        System.out.println("Ano: " + anoA + "Mês: " + mesA + "Dia: " + diaA);

        int anoBi = (anoDNasc % 2);

        int anoDiff = anoA - anoDNasc;

        // Ano Bissexto
        if (anoBi == 0) {
            System.out.println("Você nasceu em um ano Bissexto!");

        } else {
            System.out.println("Você não nasceu em um ano Bissexto!");
        }
    }

}

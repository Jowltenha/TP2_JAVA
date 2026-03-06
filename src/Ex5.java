// Calculadora de Descontos Progressivos
import java.util.Scanner;

public class Ex5 {
    static void main() {
        System.out.println("=================Calc. de Descontos Progressivos=================");

        Scanner scan = new Scanner(System.in);

        System.out.println("Digite o valor da sua compra: ");
        double valorC = scan.nextDouble();

        scan.nextLine();

        if (valorC > 1000) {

            double valorDesconto = valorC * 0.1;
            double valorTotal = valorC - valorDesconto;
            System.out.println("O valor com desconto final foi " + valorTotal);

        } else if (valorC > 500 && valorC < 1000) {

            double valorDesconto = valorC * 0.05;
            double valorTotal = valorC - valorDesconto;
            System.out.println("O valor com desconto final foi " + valorTotal);

        } else {
            System.out.println("Não teve desconto em sua compra o valor a ser pago é: " + valorC);
        }
    }
}

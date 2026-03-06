// Conversor de Moedas Enunciado
import java.util.Scanner;
public class Ex3 {
    static void main() {
        System.out.println("=================Conversor de Moedas=================");

        Scanner scan = new Scanner(System.in);

        System.out.print("Digite o valor em reais para depositar:");
        double deposito = scan.nextDouble();

        scan.nextLine();

        System.out.print("Digite a moeda que deseja converter os reais - (Euro, Dolar ou libra):");
        String moedaDD = scan.nextLine();

        System.out.println(moedaDD);

        switch (moedaDD.toLowerCase().trim()) {
            case "euro":
                double euroReal = deposito * 0.17;
                System.out.println("O seu dinheiro em real " + deposito + " foi convertido para aproximadamente " + euroReal + " em Euros");
                break;
            case "dolar":
                double dolarReal = deposito * 0.19;
                System.out.println("O seu dinheiro em real " + deposito + " foi convertido para aproximadamente " + dolarReal + " em Dolars");
                break;
            case "libra":
                double libraReal = deposito * 0.14;
                System.out.println("O seu dinheiro em real " + deposito + " foi convertido para aproximadamente " + libraReal + " em Libras");
                break;
            default:
                System.out.println("Moeda inválida ou não suportada.");
                break;
        }

    }

}

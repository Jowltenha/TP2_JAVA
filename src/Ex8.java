// Classificação de Triângulos
import java.util.Scanner;

public class Ex8 {
    static void main() {
        Scanner scan = new Scanner(System.in);

        System.out.println("=======  Classificação de Triângulos =======");

        System.out.println("Digite o primeiro lado do Triângulo: ");
        int primeiroL = scan.nextInt();

        System.out.println("Digite o segundo lado do Triângulo: ");
        int segundoL = scan.nextInt();

        System.out.println("Digite o terceiro lado do Triângulo: ");
        int terceiroL = scan.nextInt();

        if (primeiroL == segundoL && primeiroL == terceiroL && segundoL == terceiroL) {
            System.out.println("O seu triângulo é equilátero");

        }
        else if (primeiroL == segundoL || primeiroL == terceiroL || segundoL == terceiroL) {
            System.out.println("O seu triângulo é isósceles");

        }
        else {
            System.out.println("O seu triângulo é escaleno");
        }
    }
}

// Calculadora de Imposto de Renda
import java.util.Scanner;

public class Ex7 {
    static void main() {
        Scanner scan = new Scanner(System.in);

        System.out.println("======= Calculadora de Imposto de Renda Anual =======");

        System.out.println("Digite o seu salário bruto anual: R$ ");
        double salarioB = scan.nextDouble();

        double impostoTotal = 0;

        // Definição das faixas (Exemplo baseado em valores hipotéticos progressivos)
        // Faixa 1: Até 25.000 -> Isento
        // Faixa 2: De 25.001 até 50.000 -> 7.5%
        // Faixa 3: De 50.001 até 80.000 -> 15%
        // Faixa 4: Acima de 80.000 -> 22.5%
        if (salarioB <= 25000) {
            impostoTotal = 0;
        } else if (salarioB <= 50000) {
            impostoTotal = (salarioB - 25000) * 0.075;
        } else if (salarioB <= 80000) {
            impostoTotal = (25000 * 0.075) + (salarioB - 50000) * 0.15;
        } else {
            impostoTotal = (25000 * 0.075) + (30000 * 0.15) + (salarioB - 80000) * 0.225;
        }

        double salarioLiquido = salarioB - impostoTotal;

        System.out.println("Salário Bruto Anual: R$ " + salarioB);
        System.out.println("Imposto de Renda Devido: R$ " + impostoTotal);
        System.out.println("Salário Líquido Anual: R$ " + salarioLiquido);

    }
}

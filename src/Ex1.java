// Cadastro de Usuário Completo Enunciado
import java.util.Scanner;
public class Ex1 {
    static void main() {
        System.out.println("=================Cadastro de Usuário=================");

        Scanner scan = new Scanner(System.in);

        System.out.print("Digite o seu nome completo:");
        String nomeC = scan.nextLine();

        System.out.print("Digite a sua idade:");
        int idade = scan.nextInt();

        scan.nextLine();

        System.out.print("Digite o nome do seu Pai:");
        String nomeP = scan.nextLine();

        System.out.print("Digite o nome da sua Mãe:");
        String nomeM = scan.nextLine();

        System.out.println("Nome completo:" + nomeC + ", Idade:" + idade + ", Nome do Pai:" + nomeP + ", Nome da Mãe:" + nomeM + "." );

        if (nomeC.length() > nomeP.length() && nomeC.length() > nomeM.length()) {
            System.out.println("Seu nome é o mais longo de todos!");
        } else if (nomeC.length() > nomeP.length()) {
            System.out.println("Seu nome é maior que o do seu pai.");
        } else if (nomeC.length() > nomeM.length()) {
            System.out.println("Seu nome é maior que o da sua mãe.");
        } else {
            System.out.println("Seu nome não é maior que o de seus pais.");
        }

    }


}

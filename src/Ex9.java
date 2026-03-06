//  Validador de Senha Enunciado

import java.util.Scanner;

public class Ex9 {
    static void main() {
        Scanner scan = new Scanner(System.in);

        System.out.println("=================Validador de Senha=================");

        System.out.println("Digite a sua senha de Usuário: ");
        String senhaU = scan.nextLine();

        System.out.println("--- Cadastro realizado! ---");

        String tentativa;

        do {
            System.out.println("Digite sua senha de Usuário Novamente: ");
            tentativa = scan.nextLine();

            if (!tentativa.equals(senhaU)) {
                System.out.println("Senha incorreta! Tente novamente.");
            }
        } while (!tentativa.equals(senhaU));

        System.out.println("Login realizado com sucesso! Bem-vindo.");
    }
}

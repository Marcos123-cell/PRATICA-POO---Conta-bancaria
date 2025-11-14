package programa;

import Dominio.ContaBancaria;
import java.util.Scanner;

public class contaBancariaTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Bem-vindo ao maior banco do Brasil! \uD83E\uDDE1");
        System.out.print("Digite o numero da sua conta: ");
        int numeroConta = sc.nextInt();

        if (numeroConta > 999 && numeroConta < 10000) {
            System.out.println("Número validado! \u2705");
        } else {
            System.out.println("Resposta inválida! \u274C");
            System.exit(0);
        }

        sc.nextLine();

        System.out.print("\nMe informe seu nome: ");
        String nome = sc.nextLine();

        System.out.print("E agora um apelido que voce deseja que eu te chame: ");
        String apelido = sc.nextLine();

        double valorConta = 0;
        System.out.print("Ok " + apelido + ", existe um depósito inicial? (sim/nao): ");
        String simOuNao = sc.nextLine();

        if (simOuNao.equalsIgnoreCase("sim")) {
            System.out.print("Digite o valor do depósito inicial: ");
            valorConta = sc.nextDouble();
            sc.nextLine();
        }

        ContaBancaria conta = new ContaBancaria(numeroConta, nome, valorConta);
        System.out.println("\n" + conta);

        System.out.print("\nDeseja fazer mais algum depósito? (sim/nao): ");
        String simOuNao2 = sc.nextLine();

        if (simOuNao2.equalsIgnoreCase("sim")) {
            System.out.print("Digite o valor a ser depositado: ");
            double deposito = sc.nextDouble();
            conta.depositar(deposito);
            sc.nextLine();
            System.out.println("\n" + conta);
        } else {
            System.out.println("Ok " + apelido + "! \uD83E\uDDE1");
        }

        System.out.println("O senhor(a) deseja sacar algum valor? (sim/nao): ");
        String simOuNao3 = sc.nextLine();

        if (simOuNao3.equalsIgnoreCase("sim")) {
            System.out.println("Digite o valor que deseja sacar: ");
            double saque = sc.nextDouble();
            conta.sacar(saque);
            System.out.println("\nDados da conta atualizados: \n" + conta);
        } else {
            System.out.println("Ok " + apelido + ", volte sempre!");

            sc.close();
        }
    }
}
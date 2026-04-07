/**
 * SIMULANDO A APRESENTAÇÃO DUMA CONTA BANCÁRIA:
 * 
 * Vars: agenciaCl, numeroContaCl, nomeCl, saldoCl.
 * Link do desafio de base: https://github.com/digitalinnovationone/trilha-java-basico/tree/main/desafios/sintaxe
*/

import java.util.Scanner;

public class ContaBancariaTerminal {

    public static void main(String[] args) {
        String agenciaCl;
        String nomeCl;
        int numeroContaCl;
        double saldoCl;

        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Olá, bem-vindo/a ao nosso sistema!\n");
        
        System.out.println("Por favor, informe a sua agência bancária: ");
        agenciaCl = scanner.nextLine();
        System.out.println("Informe o seu nome: ");
        nomeCl = scanner.nextLine();
        System.out.println("Informe o seu número de conta bancária:");
        numeroContaCl = scanner.nextInt();
        System.out.println("Informe o seu saldo da conta bancária:");
        saldoCl = scanner.nextDouble();

        System.out.println(
            "\n" +
            "Obrigado!\n\n" +
            "Seus dados de Conta Bancária são:\n" + 

            "> Nome do/a Cliente: " + nomeCl + "\n" +
            "> Agência do/a Cliente: " + agenciaCl + "\n" +
            "> Saldo do/a Cliente: " + saldoCl + " (AKZ)\n" +
            "> Número do/a Cliente: " + numeroContaCl + "\n"
        );

        scanner.close();    // Fecha a instância criada, da classe Scanner...
    }

}

















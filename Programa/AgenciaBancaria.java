// Classe principal do sistema bancario

package Programa;

import java.util.ArrayList;
import java.util.Scanner;

public class AgenciaBancaria {

    static Scanner scanner = new Scanner(System.in);
    static ArrayList<Conta> contasBancarias = new ArrayList<>();

    public static void main(String[] args) {
        operacoes();
    }

    public static void operacoes() {
        System.out.println("--------------------------------------------------");
        System.out.println("--------------- Bem vindo ao banco ---------------");
        System.out.println("--------------------------------------------------");
        System.out.println("Selecione uma operacao que deseja realizar:");
        System.out.println("1 - Criar conta");
        System.out.println("2 - Depositar");
        System.out.println("3 - Sacar");
        System.out.println("4 - Transferir");
        System.out.println("5 - Listar contas");
        System.out.println("6 - Sair");

        int operacao = scanner.nextInt();

        switch (operacao) {
            case 1:
                criarConta();
                break;
            case 2:
                depositar();
                break;
            case 3:
                sacar();
                break;
            case 4:
                transferir();
                break;
            case 5:
                listarContas();
                break;
            case 6:
                System.out.println("Obrigado por utilizar nosso sistema!");
                System.exit(0);
            default:
                System.out.println("Operacao invalida!");
                operacoes();
                break;
        }

    }

    public static void criarConta() {
        System.out.println("\nDigite o seu nome: ");
        String nome = scanner.next();
        System.out.println("Digite o seu CPF: ");
        String cpf = scanner.next();
        System.out.println("Digite o seu email: ");
        String email = scanner.next();

        Pessoa cliente = new Pessoa(nome, cpf, email);
        Conta conta = new Conta(cliente);

        contasBancarias.add(conta);
        System.out.println("Conta criada com sucesso!");

        operacoes();
    }

    private static Conta encontrarConta(int numeroConta) {
        Conta conta = null;
        if (!contasBancarias.isEmpty()) {
            for (Conta c : contasBancarias) {
                if (c.getNumeroConta() == numeroConta) {
                    conta = c;
                }
            }
        }
        return conta;
    }

    public static void depositar() {
        System.out.println("Digite o numero da conta: ");
        int numeroConta = scanner.nextInt();

        Conta conta = encontrarConta(numeroConta);

        if (conta != null) {
            System.out.println("Digite o valor do deposito: ");
            Double valorDeposito = scanner.nextDouble();
            conta.depositar(valorDeposito);
        } else {
            System.out.println("Erro ao depositar!");
        }

        operacoes();
    }

    public static void sacar() {
        System.out.println("Digite o numero da conta: ");
        int numeroConta = scanner.nextInt();

        Conta conta = encontrarConta(numeroConta);

        if (conta != null) {
            System.out.println("Digite o valor para sacar: ");
            Double valorSaque = scanner.nextDouble();
            conta.sacar(valorSaque);
        } else {
            System.out.println("Erro ao sacar!");
        }
        operacoes();
    }

    public static void transferir() {
        System.out.println("Digite o numero da conta remetente: ");
        int numeroContaRemetenete = scanner.nextInt();

        Conta contaRemetente = encontrarConta(numeroContaRemetenete);

        if (contaRemetente != null) {
            System.out.println("Digite o numero da conta destinatario: ");
            int numeroContaDestinatario = scanner.nextInt();

            Conta contaDestinatario = encontrarConta(numeroContaDestinatario);

            if (contaDestinatario != null) {
                System.out.println("Digite o valor da transferencia: ");
                double valorTransferencia = scanner.nextDouble();

                contaRemetente.transferir(valorTransferencia, contaDestinatario);
            }
        } else {
            System.out.println("Erro ao transferir!");
        }
        operacoes();
    }

    public static void listarContas() {
        if (!contasBancarias.isEmpty()) {
            for (Conta conta : contasBancarias) {
                System.out.println(conta);
            }
        }else {
            System.out.println("Nenhuma conta cadastrada!");
        }
        operacoes();
    }

}

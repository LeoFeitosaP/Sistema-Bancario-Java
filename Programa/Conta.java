// Classe Conta

package Programa;

import utils.Utils;

public class Conta {

    private static int counterContas = 1;

    private int numeroConta;
    private Pessoa usuario;
    private Double saldo = 0.0;

    public Conta(Pessoa usuario) {
        this.numeroConta = counterContas;
        this.usuario = usuario;
        counterContas += 1;
    }

    public int getNumeroConta() {
        return numeroConta;
    }

    public void setNumeroConta(int numeroConta) {
        this.numeroConta = numeroConta;
    }

    public Pessoa getUsuario() {
        return usuario;
    }

    public void setUsuario(Pessoa usuario) {
        this.usuario = usuario;
    }

    public Double getSaldo() {
        return saldo;
    }

    public void setSaldo(Double saldo) {
        this.saldo = saldo;
    }

    public String toString() {
        return "\nNumero Conta: " + this.getNumeroConta() +
                "\nNome: " + this.getUsuario().getNome() +
                "\nCPF: " + this.getUsuario().getCpf() +
                "\nEmail: " + this.getUsuario().getEmail() +
                "\nSaldo: " + Utils.doubleToString(this.getSaldo()) +
                "\n";
    }

    public void depositar(Double valor) {
        if (valor >= 0){
            setSaldo(getSaldo() + valor);
            System.out.println("Deposito realizado com sucesso!");
        } else {
            System.out.println("Valor invalido para deposito!");
        }
    }

    public void sacar(Double valor) {
        if (valor >=0  && this.getSaldo() >= valor) {
            setSaldo(getSaldo() - valor);
            System.out.println("Saque realizado com sucesso!");
        } else {
            System.out.println("Saldo insuficiente ou valor invalido para saque!");
        }
    }

    public void transferir(Double valor, Conta contaDeposito) {
        if(valor >= 0 && this.getSaldo() >= valor) {
            this.sacar(valor);
            contaDeposito.depositar(valor);
            System.out.println("Transferencia realizada com sucesso!");
        } else {
            System.out.println("Não foi possivel realizar a transferencia!");
        }

    }
}

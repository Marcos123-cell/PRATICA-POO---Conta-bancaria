package Dominio;

public class ContaBancaria {
    private int numeroConta;
    public String nome;
    private double valorConta;
    private double deposito;
    private double saque;
    public String apelido;

    public ContaBancaria(int numeroConta, String nome, double valorConta){
        this.numeroConta = numeroConta;
        this.nome = nome;
        this.valorConta = valorConta;
    }

    public ContaBancaria(int numeroConta, String nome, double valorConta, double deposito){
        this.numeroConta = numeroConta;
        this.nome = nome;
        this.deposito = deposito;
        this.saque = saque;


    }

    public void depositar(double valor) {
        if (valor > 0) {
            this.valorConta += valor;
            System.out.println("Depósito de R$" + valor + " realizado com sucesso! 💰");
        }

        else {
            System.out.println("Valor inválido para depósito!");
        }
    }

    public void sacar(double valor){
        if(valor > 0 && valor < valorConta){
            this.valorConta -= (valor - 5);
            System.out.println("Saque de R$ " + valor + " realizado com sucesso!");
        }

        else{
            System.out.println("Saldo insulficiente!\uD83D\uDC4E");
        }


    }

    public String toString(){
        return "Conta: " + numeroConta + "\n" +
                "Titular: " + nome + "\n" +
                "Saldo Atual: " + valorConta + "\n" +
                "Cadastro feito com sucesso, seja bem-vindo ao maior banco do Brasil \uD83E\uDDE1.";

    }
}

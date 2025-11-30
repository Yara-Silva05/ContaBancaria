package entidades;

import excecoes.SaldoInsuficienteException;

public class ContaBancaria {
    protected Titular titular;
    protected Integer numeroConta;
    protected Double saldo = 0.0;

    public Titular getTitular() {
        return titular;
    }

    public void setTitular(Titular titular) {
        this.titular = titular;
    }

    public Double getSaldo() {
        return saldo;
    }

    public Integer getNumeroConta() {
        return numeroConta;
    }

    public void depositar(Double valor){
        saldo += valor;
        System.out.println("saldo pós depósito: "+ String.format("%.2f", saldo));
    }

    public void sacar(Double valor) throws SaldoInsuficienteException{
        if (valor <= saldo) {
            saldo -= valor;
            System.out.println("saldo pós saque: "+ String.format("%.2f", saldo));
        }else {
            throw new SaldoInsuficienteException();
        }
    }

}


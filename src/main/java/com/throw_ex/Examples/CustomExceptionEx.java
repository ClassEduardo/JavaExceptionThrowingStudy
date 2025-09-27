package com.throw_ex.Examples;

class SaldoInsuficienteException extends Exception {
    public SaldoInsuficienteException(String mensagem) {
        super(mensagem);
    }
}

public class CustomExceptionEx {
    public static void Sacar(double saldo, double valor) throws SaldoInsuficienteException{
        if(valor > saldo) {
            throw new SaldoInsuficienteException("Saldo insuficiente para saque.");
        }

        System.out.println("Saque realizado com sucesso!");
    }

    public static void main(String[] args) {
        try {
            Sacar(100, 200);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
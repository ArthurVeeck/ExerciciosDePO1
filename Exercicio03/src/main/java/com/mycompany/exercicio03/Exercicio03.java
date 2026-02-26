

package com.mycompany.exercicio03;


public class Exercicio03 {

    public static void main(String[] args) {
        ContaBancaria objconta = new ContaBancaria();
        objconta.titular = "Arthur";
        objconta.saldo = 5000;
        objconta.valor = -8000;
        objconta.imprimir();
        objconta.depositar();
        objconta.sacar();
        objconta.mostrarSaldo();
        
    }
}


package com.mycompany.exercicio03;


public class ContaBancaria {
    String titular;
    double saldo;
    double valor;
    
    public void imprimir(){
        System.out.println(titular);
    }
    
    public void depositar(){
        if(valor > 0){
            System.out.println("Depositando: "+ valor);
            saldo = saldo + valor;
            System.out.println(saldo);
        }else{
            System.out.println("Não é possivel depositar um valor negativo!!");
        }
    }
    
    public void sacar() {
        if(valor <= saldo && valor > 0){
            System.out.println("Sacando: "+ valor);
            saldo = saldo - valor;
            System.out.println(saldo);
        }else{
            System.out.println("Não é´possivel sacar um valor maior que o saldo ou valor negativo!!");
        }
    }
    
    public void mostrarSaldo(){
        System.out.println("Seu saldo atual é: " + saldo);
    }
}

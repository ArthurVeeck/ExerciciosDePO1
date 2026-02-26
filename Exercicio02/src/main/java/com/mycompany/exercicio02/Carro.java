
package com.mycompany.exercicio02;


public class Carro {
    String marca;
    String modelo;
    boolean ligado;
    
    public void imprimir(){
        System.out.println("Qual é a marca do carro? " + marca);
        System.out.println("Qual é o modelo do carro? " + modelo);
    }
    
    public void ligar(){
        ligado = true;
        }
    
    public void desligar(){
        ligado = false;
    }
    
    public void status(){
        if(ligado == true){
            System.out.println("Carro ligado!");
        }else{
            System.out.println("Carro desligado!");
        }
    }
}

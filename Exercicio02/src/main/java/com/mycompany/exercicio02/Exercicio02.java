

package com.mycompany.exercicio02;


public class Exercicio02 {

    public static void main(String[] args) {
        Carro objcarro = new Carro();
        objcarro.marca = "Fiat";
        objcarro.modelo = "Tempra";
        objcarro.imprimir();
        objcarro.status();
        
        System.out.println("________________________________________");
        
        Carro objcarro2 = new Carro();
        objcarro2.marca = "Fiat";
        objcarro2.modelo = "Tempra";
        objcarro2.imprimir();
        objcarro2.ligar();
        objcarro2.status();
    }
}

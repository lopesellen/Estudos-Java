
package com.mycompany.biblioteca;

public class Biblioteca {

    public static void main(String[] args) {
        double multaLivro1 = calcularMulta(5, 2.0);
        double multaLivro2 = calcularMulta(10, 2.0);
        System.out.println("Multa do Livro 1: R$ " + multaLivro1);
        System.out.println("Multa do Livro 2: R$ " + multaLivro2);
    }
    
    public static double calcularMulta(int diasAtraso, double taxaMulta) {
        return diasAtraso * taxaMulta;
    }
}
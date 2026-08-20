package com.mycompany.vetor01;

public class Vetor01 {

    public static void main(String[] args) {
        int n [] = {3,2,6,7,5,4}; //o vetor é um objeto
        System.out.println("Total de casas de N " + n.length); //atributo length é tamanho(comprimento) do vetor
        
        for (int c = 0; c <= 5; c++) {
            System.out.println("Na posição " + c +" temos o valor " + n[c]);
        }
    }
}

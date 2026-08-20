package com.mycompany.sistemagatos;
import java.util.Scanner;

public class SistemaGatos {
    

    public static void main(String[] args) {
        cadastrarGatos();
        double soma = tempGatos();
        double media = calcularMedia(soma);
        System.out.println("A media e: " + media);
    }
    
    public static void cadastrarGatos(){
        double soma2 = 0; 
        Scanner scanner = new Scanner(System.in);
        
        for (int i = 1; i < 5; i++) {
            System.out.println("Cadastrar gato:");
            String nome = scanner.nextLine();
            
            System.out.println("Digite o peso do gato:");
            double peso = scanner.nextDouble();
            
            soma2 = soma2 + peso;
            scanner.nextLine();
        }
        double media = soma2/4;
        System.out.println("A média dos pesos é: " + media);
            
    }
    
    public static double tempGatos(){
        double soma = 0;
        for (int i = 1; i < 6; i++) {
            System.out.println("Digite a temperatura do gato " + i + ":");
            Scanner scanner = new Scanner(System.in);
            double temperatura = scanner.nextDouble();
            verificarTemp(temperatura);
             soma = soma + temperatura;
        }
            return soma;
            
    }
    
    public static double calcularMedia(double soma){
         double media = soma/5;
         return media;
    } 
    
    public static void verificarTemp(double temperatura){
        if (temperatura < 37.5) {
            System.out.println("Abaixo do normal.");
        }else if (temperatura >= 37.5 && temperatura <= 39.2) {
            System.out.println("Temperatura normal.");
        }else if (temperatura > 39.2) {
            System.out.println("Febre alta!");
        }else{
            System.out.println("Valor inválido.");
        }
    }
}


package com.mycompany.exvetores;
import java.util.Scanner;
public class ExVetores {

    public static void main(String[] args) {
        double pesos[] = new double[5];
        String nomes[] = new String[5];      
        cadastrarNomes(nomes);
        cadastrarPesos(pesos);
        status(nomes, pesos);  
        double media = calcularMedia(pesos);
        System.out.println("A média dos pesos é: " + media);
        double maiorPeso = maiorPeso(pesos);
        System.out.println("O maior valor é: " + maiorPeso);
    }
    
    static void cadastrarNomes(String nomes[]){
        Scanner scanner = new Scanner(System.in);
        for (int i = 0; i < nomes.length; i++) {
            System.out.println("Informe o nome do animal: ");
            nomes[i] = scanner.nextLine();
        }    
    }
    
    static void cadastrarPesos(double pesos[]){
        Scanner scanner = new Scanner(System.in);
        for (int p = 0; p < pesos.length; p++) {
            System.out.println("Informe o peso: ");
            pesos[p] = scanner.nextDouble();        
        }      
    }
    
    static double calcularMedia(double pesos[]){
        double soma = 0;
        
        for (int p = 0; p < pesos.length; p++) {
            soma += pesos[p];
        }
        return soma/pesos.length;   
    }
    
    static double maiorPeso(double pesos[]){
        double maior = pesos[0];
        
        for (int p = 1; p < pesos.length; p++) {
            if (pesos[p] > maior) {
                maior = pesos[p];
            }
        }
        return maior;
    }
    
    static void status(String nomes[], double pesos[]){
        for (int i = 0; i < nomes.length; i++) {
            System.out.println("Nome: " + nomes[i]);
            System.out.println("Peso: " + pesos[i]);
            System.out.println("------------------------");
    }
    
    }
}

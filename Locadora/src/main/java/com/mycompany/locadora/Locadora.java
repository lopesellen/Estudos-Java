
package com.mycompany.locadora;
import java.util.Scanner;

public class Locadora {

    public static void main(String[] args) {
        //cadastro();
        aplicarDesconto(5);
    }
    
    public static void cadastro(){
        Scanner scanner = new Scanner(System.in);
        for (int i = 0; i <= 4; i++) {  
            System.out.println("Nome do cliente:");
            String nome = scanner.nextLine();
            
            System.out.println("Nome do filme: ");
            String filme = scanner.nextLine();   
        }     
    }
    
    public static void aplicarDesconto(int dias){
        double desconto = 0;
        double total = 0;
        total = dias * 8;
        
            if (dias >= 5) {           
                desconto = (dias * 8) * 10/100;
                total = total - desconto;
            
                System.out.println("O valor com desconto é: " + total);
            }else if (dias < 5 && dias > 0) {
                System.out.println("O valor sem desconto é: " + total);
        }else{
                System.out.println("Valor inválido.");
            }
            
//        double precoOriginal = 150.0;
//        double percentualDesconto = 12.0; // 12% de desconto
//
//        double valorDesconto = precoOriginal * (percentualDesconto / 100.0);
//        double precoFinal = precoOriginal - valorDesconto;
//
//        System.out.println("Valor do desconto: R$ " + valorDesconto);
//        System.out.println("Preço final com desconto: R$ " + precoFinal);
    }
}

package com.mycompany.estruturascondicionais;
import java.util.Scanner;

public class EstruturasCondicionais {

    public static void main(String[] args) {
        System.out.println("--------------------------------");
        System.out.println("Bem vindo ao canal! Temos as opcoes: ");
        System.out.println("1 - Se inscrever");
        System.out.println("2 - Dar like no video");
        System.out.println("3 - Compartilhar com os amigos");
        System.out.println("4 - Ativar notificacoes");
        System.out.print("Digite a opcao desejada: ");
        
        int opcao;
        try (Scanner scanner = new Scanner(System.in)) {
            opcao = scanner.nextInt();
        }
        
        String mensagem = switch(opcao){
            case 1 -> "Obrigada por se inscrever!";
            case 2 -> "Obrigada pelo like";
            case 3 -> "Obrigada por compartilhar!";
            case 4 -> "Obrigada por ativar as notificacoes!";
            default -> "Opcao invalida.";     
        };
        
        System.out.println(mensagem);
    }
}

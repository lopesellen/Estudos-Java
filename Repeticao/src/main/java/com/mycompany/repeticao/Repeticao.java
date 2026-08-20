package com.mycompany.repeticao;

import java.util.Scanner;


public class Repeticao {
    
    static double temperatura;

    public static void main(String[] args) {
        classificar();
        mediaTemp();
        solicitarSenha();
        valorPh();
        lerNum();
    }
    
    public static void classificar(){ 
        System.out.println("Informe a temperatura: ");
        Scanner scanner = new Scanner(System.in);
        double temperatura = scanner.nextDouble();
        if(temperatura > 38.0){
            System.out.println("Febre Alta!");
        }else if (temperatura > 37.0 && temperatura <= 38.0) {
            System.out.println("Temperatura moderada.");
        }else if (temperatura >= 36.0 && temperatura <= 37.0) {
            System.out.println("Febricula.");
        }else {
            System.out.println("Normal.");
        }
    }
    public static void mediaTemp(){
        double soma = 0;
        
        for (int i = 0; i < 12; i++) {  //laço for utilizado porque se tem estabelecidoo num de repetições.
            System.out.println("Digite uma temperatura: ");    
            Scanner scanner = new Scanner(System.in);
            double temperatura = scanner.nextDouble();
            soma = soma + temperatura;
        }
            double media = soma/12;
            System.out.println("A média é: " + media);
    }
    
    public static void solicitarSenha(){
        String senha;
        do {    //é apropriado porque a validação acontece no final, nesse caso a senha é sempre solicitada até acertar.
            System.out.println("Digite a senha: ");
            Scanner scanner = new Scanner(System.in);
            senha = scanner.nextLine();        
        } while (!senha.equals("3244"));
        System.out.println("Senha correta!");
    }
    
    public static void valorPh(){
        int ph = 0;
        do { //solicitação de valores até digitar um valor inválido.
            System.out.println("Digite o pH: ");
            Scanner scanner = new Scanner(System.in);
            ph = scanner.nextInt();
        } while (ph >= 0 && ph <= 14);
        System.out.println("pH invalido.");
    }
    
    public static void lerNum(){
        double num;
        
        do { //mais adequado pois solicitará valores até forçar parada com -1. 
            System.out.println("Digite um valor: ");
            Scanner scanner = new Scanner(System.in);
            num = scanner.nextDouble();
        } while (num != -1); //retorno booleano
        System.out.println("Programa encerrado.");
    }
}

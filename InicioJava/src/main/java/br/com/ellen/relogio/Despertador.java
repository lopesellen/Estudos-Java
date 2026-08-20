package br.com.ellen.relogio;

public class Despertador {
    int horas;
    int minutos;
    int soneca;
    
     void ativarSoneca(int s){ //método precisa ser static para chamar dentro do public static void main
        this.minutos = this.minutos + s; 
         
    }
    
     void agendarAlarme(){ //retorna string mas utiliza parâmetros inteiros
         this.minutos = minutos;
         System.out.println("Alarme agendado para " + horas + ":" + minutos);
    }
}

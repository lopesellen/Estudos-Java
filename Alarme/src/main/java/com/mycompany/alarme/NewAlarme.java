
package com.mycompany.alarme;

public class NewAlarme {

    int minutos;
    
    void informarHoras(int horas, int minutos, int segundos) {
    this.minutos = minutos;
    System.out.println("Infome a hora: " + horas);
    System.out.println("Infome os minutos: " + minutos);
    System.out.println("Infome os segundos: " + segundos);
}
    void adiar(int add){
        this.minutos = add + this.minutos;
        System.out.println("Adiado: " + (this.minutos));
    }
    
    void status (){
        
    }
            
}





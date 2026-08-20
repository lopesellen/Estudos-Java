
package com.mycompany.alarme;

public class Alarme {

    public static void main(String[] args) {
        NewAlarme a = new NewAlarme();
        a.informarHoras(23, 27, 15);
        a.adiar(7);
        a.status();
    }
}

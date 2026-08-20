/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.novaaula;

/**
 *
 * @author Ellen Lopes
 */
public class Novaaula {

    public static void main(String[] args) {
        Caneta c1 = new Caneta();
        c1.cor = "Azul";
        c1.ponta = 0.5f;
        c1.tampar();
        c1.rabiscar();
        c1.status();       
        
        System.out.println("----------------------");
        
        Caneta c2 = new Caneta();
        c2.modelo = "Ellenzinha";
        c2.cor = "Preta";
        c2.destampar();
        c2.status();
        c2.rabiscar();
    }
}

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
        c1.modelo = "Bic Cristal";
        c1.cor = "azul";
        //c1.ponta = 0.5; - atributo privado
        c1.carga = 2; //protegido mas funciona dentro do método principal main que utiliza o objeto
                      //c1 que é uma caneta
        //c1.tampada = true;
        c1.destampar();
        c1.status();
        c1.rabiscar();
    }
}

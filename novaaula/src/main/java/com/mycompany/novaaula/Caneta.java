/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.novaaula;

/**
 *
 * @author Ellen Lopes
 */
public class Caneta {
    String modelo;
    String cor;
    float ponta;
    int carga;
    boolean tampada;
    
    void status(){
        System.out.println("Uma caneta "+ this.cor);
        System.out.println("Esta tampada?" + this.tampada);
        System.out.println("Modelo: " + this.modelo);
    }
    
    void rabiscar(){
        if (this.tampada == true){
            System.out.println("Erro! nao posso rabiscar");
        }else{
            System.out.println("Estou rabiscando");
        }
    }
    
    void tampar(){
        this.tampada = true;
    
    }
    
    void destampar(){
        this.tampada = false;
    }
}
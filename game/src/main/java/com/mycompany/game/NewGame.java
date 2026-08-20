/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.game;

/**
 *
 * @author Ellen Lopes
 */
public class NewGame {
    boolean save;
    String personagem;
    int munição;
    int deaths;
    
    void status(){
        System.out.println("Personagem:" + personagem);
        System.out.println("Munição:" + munição);
        System.out.println("Mortes: " + deaths);
        
    }
    
    void seguir(){
        if(this.save == true){
            System.out.println("Jogo salvo. Pode seguir.");
        }else{
            System.out.println("Precisa salvar o jogo.");
        }   
    }
    void ok(){
        this.save = true;
    }
    
    void salvar(){
        this.save = false;
    }
    
    
    
    
}
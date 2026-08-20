/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.game;

/**
 *
 * @author Ellen Lopes
 */
public class Game {

    public static void main(String[] args) {
        NewGame c1 = new NewGame();
        c1.personagem = "Leon";
        c1.munição = 363;
        c1.deaths = 3;
        c1.status();
        c1.ok();
        c1.seguir();

        System.out.println("-----------------");
        NewGame c2 = new NewGame();
        c2.personagem = "Claire";
        c2.munição = 250;
        c2.deaths = 2;
        c2.status();
        c2.salvar();
        c2.seguir();
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package br.com.ellen.relogio;

import br.com.ellen.relogio.Despertador;

/**
 *
 * @author Ellen Lopes
 */
public class InicioJava {

    public static void main(String[] args) {
        Despertador d = new Despertador();
        d.ativarSoneca(5);
        d.agendarAlarme(); //argumentos - valores recebidos de parâmetro
    }
    
    
}

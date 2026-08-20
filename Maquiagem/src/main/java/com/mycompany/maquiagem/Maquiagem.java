/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.maquiagem;

/**
 *
 * @author Ellen Lopes
 */
public class Maquiagem {

    public static void main(String[] args) {
        LojaMake m = new LojaMake();
        m.setCliente("Jill");
        m.acessarCadastro();
        m.setQuantidade(8);
        m.setNumItens(2);
        m.adicionarProduto();
        m.setExcluir(2);
        m.excluirItem();
        m.setPreço(150);
        m.estadoAtual();
        m.aplicarDesconto();
    }
}

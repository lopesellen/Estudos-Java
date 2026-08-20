
package com.mycompany.make;

public class Make {

    public static void main(String[] args) {
        LojaMake m = new LojaMake();
        m.setCliente("Jill");
        m.acessarCadastro();
        m.setQuantidade(4);
        m.estoque();
        m.setPreço(150);
        m.estadoAtual();
        m.aplicarDesconto();
    }
}



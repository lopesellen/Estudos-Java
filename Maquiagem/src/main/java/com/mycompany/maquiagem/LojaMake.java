/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.maquiagem;

public class LojaMake {
    private String cliente;
    private int documento;
    public int produto;
    public int quantidade;
    public String cor;
    public float preço;
    public boolean status;
    public int numItens;
    public int excluir;
    
    public void acessarCadastro() {
        if (this.getStatus() == true) {
            System.out.println("Login efetuado com sucesso.");
        }else{
            System.out.println("Precisa ter cadastro.");
        }
    }
    
    
    public void estadoAtual(){
        System.out.println("Cliente: " + this.getCliente());
        System.out.println("Status: " + this.getStatus());
        System.out.println("Quantidade atual de itens: " + (this.getQuantidade() - this.getNumItens()) );  
        System.out.println("Itens adicionados:" + this.getNumItens());
        System.out.println("Carrinho atualizado: " + this.getQuantidade());
        //System.out.println("Itens removidos: " + (this.getQuantidade() - this.getExcluir()) );
        System.out.println("Preco: " + this.getPreço());
    }
    
    public void estoque() {
        System.out.println("Quantidade de estoque: " + this.getQuantidade());
        if (this.getQuantidade() > 0) {
            System.out.println("Produto em estoque.");
        }else{
            System.out.println("Produto indisponível.");
        }
    }
    
    public void adicionarProduto(){
        this.setQuantidade(this.getQuantidade() + this.getNumItens());
        if (this.getNumItens() > 0) {
            System.out.println("Produto adicionado com sucesso.");
        }
    }
    
    public void excluirItem(){
        if(this.getExcluir() > 0){
        this.setExcluir(this.getQuantidade() - this.getExcluir());
        System.out.println("Excluido com sucesso.");
            
        }else{     
            
        System.out.println("Numero invalido. Tente novamente.");
        }
    }
    
    public void aplicarDesconto(){
        float d = 0.7f;
        this.setPreço(this.getPreço() * d);
        System.out.println("Novc preco: " + this.getPreço());
    }
    
    
    
    public LojaMake(){
        this.quantidade = 0;
        this.status = true;
    }
    
    public String getCliente() {
        return cliente;
    }

    public int getDocumento() {
        return documento;
    }

    public int getProduto() {
        return produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public String getCor() {
        return cor;
    }

    public float getPreço() {
        return preço;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public void setDocumento(int documento) {
        this.documento = documento;
    }

    public void setProduto(int produto) {
        this.produto = produto;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public void setPreço(float preço) {
        this.preço = preço;
    }

    public boolean getStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = true;
    } 


    public int getNumItens() {
        return numItens;
    }

    public void setNumItens(int numItens) {
        this.numItens = numItens;
    }

    public int getExcluir() {
        return excluir;
    }

    public void setExcluir(int excluir) {
        this.excluir = excluir;
    }
    
    
    
}



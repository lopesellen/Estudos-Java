
package com.mycompany.make;

public class LojaMake {
    private String cliente;
    private int documento;
    public int produto;
    public int quantidade;
    public String cor;
    public float preço;
    public boolean status;
    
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
        System.out.println("Disponibilidade do produto: " + this.getQuantidade());  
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
    
    
    
    
    
}

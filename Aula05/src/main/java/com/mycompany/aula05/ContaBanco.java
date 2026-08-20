
package com.mycompany.aula05;

public class ContaBanco {
    public int numConta;
    protected String tipo;
    private String dono;
    private float saldo;
    private boolean status; 
    
    //Métodos Personalizados
    public void estadoAtual(){
        System.out.println("---------------------------------");
        System.out.println("Conta: " + this.getNumConta());
        System.out.println("Tipo: " + this.getTipo());
        System.out.println("Dono: " + this.getDono());
        System.out.println("Saldo: " + this.getSaldo());
        System.out.println("Status: " + this.getStatus());
    }
    
    public void abrirConta(String t){
        this.setTipo(t);
        this.setStatus(true);
        if (t == "CC") {
            this.setSaldo(50);
        }else if(t == "CP") {
            this.setSaldo(150);
        }
        System.out.println("Conta aberta com sucesso!");      
    }
    
    public void fecharConta(){
        if (this.getSaldo() > 0) {
            System.out.println("Conta nao pode ser fechada pois tem dinheiro ainda.");
        }else if(this.getSaldo() < 0) {
            System.out.println("Conta nao pode ser fechada porque há débito");
        }else{
            this.setStatus(false);
            System.out.println("Conta fechada com sucesso.");
        }
    }
    
    public void depositar(float v){
        if (this.getStatus()) {
            this.setSaldo(this.getSaldo() + v);
            System.out.println("Deposito realizado na conta de " + getDono());
        }else{
            System.out.println("Conta fechada, não pode depositar.");
        }
    }
    
    public void sacar(float v){
        if (this.getStatus()) {
            if (this.getSaldo() >= v) {
                this.setSaldo(this.getSaldo() - v);
                System.out.println("Saque realizado com sucesso" + this.getDono());
            }else{
                System.out.println("Saldo negativo, nao pode sacar.");
            }
        }
    }
    
    public void pagarMensal(){
        int v = 0;
        if (this.getTipo() == "CC") {
            v = 12;        
        }else if (this.getTipo() == "CP") {
            v = 20;
        }
        if (this.getStatus()) {
            this.setSaldo(this.getSaldo() - v);
            System.out.println("Mensalidade paga com sucesso por " + this.getDono());
        }else {
            System.out.println("Não foi possível pagar a conta, pois ela esta fechada.");
        }
    }
    
    public void statusConta () {
        if (this.getStatus() == true) {      
            System.out.println("A conta esta aberta.");
        }else{
            System.out.println("A conta esta fechada.");
        }
        
    }
    
    //Métodos Especiais
    public ContaBanco(){  //Construtor
        this.saldo = 0;
        this.status = false;
    }

    public void setNumConta(int numConta) {
        this.numConta = numConta;
    }

    public int getNumConta() {
        return this.numConta;
    }

    public String getTipo() {
        return tipo;
    }

    public String getDono() {
        return dono;
    }

    public float getSaldo() {
        return saldo;
    }

    public boolean getStatus() {
        return status;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setDono(String dono) {
        this.dono = dono;
    }

    public void setSaldo(float saldo) {
        this.saldo = saldo;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }
    
    
    
    
    
    
    
    
    
    
}


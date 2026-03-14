package com.sgp.modelo;

public class Carro {

    private String marca;
    private String modelo;
    private int ano;
            //construtor
    public Carro(String marca, String modelo, int ano) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
    }
            //Construtor padrão
    public Carro() {
        this.marca = "Chevrole";
        this.modelo = "Opala";
        this.ano = 1998;
    }
            //saudação
    public void mostrarCidade() {
        System.out.println("O Carro " + modelo + ",Da marca " + marca + ",Do ano " + ano + ".");
    }
            //get
    public String getMarca() {
        return marca;
    }
    public String getModelo() {
        return modelo;
    }
    public int getAno() {
        return ano;
    }
        
        //set
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
        public void setAno(int ano) {
        this.ano = ano;
    }

    @Override
    public String toString() {
        return "Carro [marca = " + marca +
                ", modelo = " + modelo +
                ", ano = " + ano + "]";
    }
        public static void imprimirMenu() {
        System.out.println("Menu de acesso");
        System.out.println("");
        System.out.println("");
        System.out.println("");
        System.out.println("");
        System.out.println("");
        System.out.println("");
    }

    public static int receberOp()
}
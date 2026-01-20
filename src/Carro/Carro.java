package Carro;
public class Carro {
    private String marca;
    private String modelo;
    private int ano;
    private double preco;
    private String descricao;
    private String placa;
    public Carro(String marca, String modelo, int ano, double preco, String descricao) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.preco = preco;
        this.descricao = descricao;
    }
    public Carro(){}
    public String getPlaca(){return placa;}
    public void setPlaca(String placa){this.placa = placa;}
    public String getMarca() {return marca;}
    public void setMarca(String marca) {this.marca = marca;}
    public String getModelo() {return modelo;}
    public void setModelo(String modelo) {this.modelo = modelo;}
    public double getPreco() {return preco;}
    public void setPreco(double preco) {this.preco = preco;}
    public int getAno() {return ano;}
    public void setAno(int ano) {this.ano = ano;}
    public String getDescricao() {return descricao;}
    public void setDescricao(String descricao){this.descricao = descricao;}
}

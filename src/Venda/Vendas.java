package Venda;
import java.util.UUID;

public class Vendas {
    private static String codigo_venda;

    public static String getCodigo_venda() {return codigo_venda;}
    public void setCodigo_venda(String codigo_venda) {Vendas.codigo_venda = codigo_venda;}

    public String codigoVenda() {
        String codigo = "";
        setCodigo_venda(codigo);
        UUID id = UUID.randomUUID();
        codigo = id.toString();
        return codigo;
    }

    public double aliquota(){
        return 0.14;
    }

    public double Imposto(double valor) {
        return (int)valor * aliquota();
    }
    
    public void notaFiscal(String modelo, String Marca, String nome, String telefone, int preco, double imposto){
        System.out.println("Nota Fiscal do pedido");
        System.out.println("Modelo do veículo: " + modelo + "\n" +
                           "Marca: " + Marca + "\n" +
                            "Nome do cliente: " + nome + "\n" +
                            "Telefone: " + telefone + "\n" +
                            "Preço: " + preco + "\n" +
                            "Codigo de venda: " + codigoVenda() + "\n" +
                            "Imposto: " + Imposto(imposto));
    }
}


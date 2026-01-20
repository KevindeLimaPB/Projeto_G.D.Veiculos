package Main;
import Carro.Carro;
import Clientes.Clientes;
import Venda.Vendas;
import java.util.Map;
import java.util.Scanner;
import java.util.HashMap;
public class Main {
    public static void main(String[] args){
        Carro carro = new Carro();
        Clientes cliente = new Clientes();
        HashMap<String, Carro> carros = new HashMap<>();
        HashMap<String, Clientes> clientes = new HashMap<>();
        HashMap<String, Map<String, Double>> venda = new HashMap<>();
        Vendas vendas = new Vendas();
        Scanner entrada = new Scanner(System.in);
        int opcao;
        do {
            System.out.println("****GERENCIAMENTO DE CARRO****");
            System.out.println("1 - Cadastrar Veículo");
            System.out.println("2 - Cadastrar Cliente");
            System.out.println("3 - Realizar Vendas");
            System.out.println("4 - Lista de Veículos");
            System.out.println("5 - Lista de Clientes");
            System.out.println("6 - Lista de vendas");
            System.out.println("7 - Sair");
            opcao = entrada.nextInt();
            entrada.nextLine();

            switch (opcao) {
                case 1:
                    System.out.println("****ADICIONAR VEÍCULO****");

                    System.out.println("Informe a Placa do carro: ");
                    String placa = entrada.nextLine();
                    carro.setPlaca(placa);
                    System.out.println("Informe a marca: ");
                    String marca = entrada.nextLine();
                    carro.setMarca(marca);
                    System.out.println("informe o modelo: ");
                    String modelo = entrada.nextLine();
                    carro.setModelo(modelo);
                    System.out.println("Informe a descrição: ");
                    String descricao = entrada.nextLine();
                    carro.setDescricao(descricao);
                    System.out.println("Informe o ano de lançamento: ");
                    int ano = entrada.nextInt();
                    carro.setAno(ano);
                    System.out.println("Informe o preço: ");
                    double preco = entrada.nextDouble();
                    carro.setPreco(preco);
                    carros.put(placa,new Carro(marca,modelo,ano,preco,descricao));
                    break;
                case 2:
                    System.out.println("****CADASTRAR CLIENTES****");

                    System.out.println("Informe o CPF do cliente: ");
                    String cpf =  entrada.nextLine();

                    System.out.println("Informe o nome: ");
                    String nome = entrada.nextLine();
                    cliente.setNome(nome);
                    System.out.println("Informe o Endereço: ");
                    String endereco = entrada.nextLine();
                    cliente.setEndereco(endereco);
                    System.out.println("Informe o telefone: ");
                    String telefone = entrada.nextLine();
                    cliente.setTelefone(telefone);
                    clientes.put(cpf, new Clientes(nome, endereco, telefone));
                    break;
                case 3:
                    HashMap<String, Double> valores = new HashMap<>();
                    if (carros.isEmpty()){
                        System.out.println("Carro não adicionados!");
                        break;
                    }
                    if (clientes.isEmpty()){
                        break;
                    }
                    System.out.println("Carros á venda: " + "\n");
                        for(Map.Entry<String, Carro> ImprimirCarro : carros.entrySet()) {
                            String chave = ImprimirCarro.getKey();
                            Carro car = carros.get(chave);
                            System.out.println("Nome do Carro: " + car.getModelo() + "\n" +
                                                "Marca: " + car.getMarca() + "\n" +
                                                "Preço: " + car.getPreco() + "\n" +
                                                "Descrição: " + car.getDescricao());
                            System.out.println("--------------------");
                        }
                        String nomeC = " ";
                        double valor = 0.0;
                        String marcaCar = " ";
                        for(Carro c : carros.values()) {
                            nomeC = c.getModelo();
                            valor =  c.getPreco();
                            marcaCar = c.getMarca();
                        }
                            System.out.println("Informe o nome do carro que deseja: ");
                            String nomeCar = entrada.nextLine();

                        if (nomeC.equalsIgnoreCase(nomeCar)) {
                            System.out.println("Carro encontrado, Informe o cpf do cliente que deseja comprar: ");
                            String CPFCliente = entrada.nextLine();

                        if (clientes.containsKey(CPFCliente)){

                            System.out.println("Cliente encontrado!");
                            Clientes clientes1 = clientes.get(CPFCliente);
                            vendas.notaFiscal(nomeCar, marcaCar, clientes1.getNome(), clientes1.getTelefone(), (int) valor, vendas.Imposto(valor));
                            valores.put(nomeCar,valor);
                            venda.put(CPFCliente, valores);
                        }else {
                            System.out.println("Cliente não encontrado");
                        }
                }else {
                            System.out.println("Carro não encontrado");
                        }
                    break;
                case 4:
                    if (carros.isEmpty()){
                        System.out.println("Lista de carros vazia!");
                        break;
                    }

                    System.out.println("****LISTA DE VEÍCULOS****");
                    System.out.println("Veículos: " + "\n");
                    for (Map.Entry<String, Carro> lista_carros: carros.entrySet()){
                        String chave1 = lista_carros.getKey();
                        Carro car = lista_carros.getValue();
                        System.out.println("Placa: " + chave1 + "\n" +
                                "Nome do Carro: " + car.getModelo() + "\n" +
                                "Marca: " + car.getMarca() + "\n" +
                                "Preço: " + car.getPreco() + "\n" +
                                "Descrição: " + car.getDescricao());
                        System.out.println("--------------------");
                    }
                    break;
                case 5:
                    if (clientes.isEmpty()){
                        System.out.println("Nenhum cliente adicionado");
                        break;
                    }
                    for (Map.Entry<String, Clientes> lista_clientes : clientes.entrySet()){
                        String chave2 = lista_clientes.getKey();
                        Clientes clientes1 = lista_clientes.getValue();
                        System.out.println("CPF: " + chave2 + "\n" +
                                            "Nome: " + clientes1.getNome() + "\n" +
                                            "Endereço: " + clientes1.getEndereco() + "\n" +
                                            "Telefone: " + clientes1.getTelefone());
                        System.out.println("-------------------");
                    }
                    break;
                case 6:
                    if (venda.isEmpty()){
                        System.out.println("Nenhuma compra foi feita!");
                        break;
                    }
                    for (Map.Entry<String,Map<String, Double>> lista_Vendas : venda.entrySet()){
                        String chave3 = lista_Vendas.getKey();
                        Clientes cl = clientes.get(chave3);
                        Map<String, Double> valors = lista_Vendas.getValue();

                        for (Map.Entry<String, Double> lista_valores : valors.entrySet()){
                            System.out.println("Nome: " + cl.getNome() + "\n" +
                                                "CPF: " + chave3 + "\n" +
                                                "Modelo do veículo: " + lista_valores.getKey() + "\n" +
                                                "Preço: " + lista_valores.getValue());
                            System.out.println("----------------------");
                        }

                    }
                    break;
                case 7:
                    System.out.println("Você saiu do sistema");
                    break;
                default:
                    System.out.println("Número inválido");
                    break;
            }
        }while (opcao != 7);
    }
}

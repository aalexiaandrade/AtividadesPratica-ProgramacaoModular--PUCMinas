/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package atividadeavaliativa2;

import java.util.ArrayList;

/**
 *
 * @author 1538464
 */
public class Executivo extends Aluguel{

    public Executivo(String nomeCliente, int quantidadeDias, double valorTotal, StatusAluguel status) {
        super(nomeCliente, quantidadeDias, valorTotal, status);
    }

    public ArrayList<Veiculo> getVeiculos() {
        return veiculos;
    }

    public void setVeiculos(ArrayList<Veiculo> veiculos) {
        this.veiculos = veiculos;
    }
    
    @Override
    public void exibirDetalhes(){
        System.out.println("Nome cliente: " + super.getNomeCliente() +
                "\n Dias: " + super.getQuantidadeDias()+
                "\n Valor Total: " + super.getValorTotal()+
                "\n Status: " + super.getStatus());
    }
}

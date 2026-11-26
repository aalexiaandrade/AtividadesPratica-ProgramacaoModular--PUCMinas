/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package atividadeavaliativa2;

import java.util.ArrayList;
import java.util.Iterator;

/**
 *
 * @author 1538464
 */
public class AluguelAutomovel {
    ArrayList<Veiculo> veiculos = new ArrayList<>();
    ArrayList<Aluguel> alugueis = new ArrayList<>();
    
    public void associarVeiculoAluguel(String cliente, Veiculo veiculo){
        for(Aluguel aluguel : alugueis){
            
        }
    }
    
    public void veiculosCadastrados(){
        for (Veiculo veiculo : veiculos) {
            veiculo.exibirDetalhes();
        }
    }
    
    public void alugueisCadastrados(){
        for (Aluguel aluguel : alugueis) {
            aluguel.exibirDetalhes();
        }
    }
    
    public void veiculosDisponiveis(){
        for (Veiculo veiculo : veiculos) {
            if (veiculo.getStatus().equals(StatusVeiculo.DISPONIVEL)){
                veiculo.exibirDetalhes();
            }
        }
    }
        
    public void removerVeiculosManutencao() {
        Iterator<Veiculo> it = veiculos.iterator();

        while (it.hasNext()) {
            Veiculo veiculo = it.next();

            if (veiculo.getStatus() == StatusVeiculo.MANUTENCAO) {
                it.remove();
            }
        }
        System.out.println("Veiculos com status manutenção foram removidos com sucesso.");
    }    
}

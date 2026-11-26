/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package atividadeavaliativa2;

import java.util.Scanner;

/**
 *
 * @author 1538464
 */
public class AtividadeAvaliativa2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        AluguelAutomovel aa = new AluguelAutomovel();
        
        Moto moto = new Moto(150, "SHX4B06", "Fazer", 2023, 200.00, 18000.0, StatusVeiculo.DISPONIVEL);
        Carro carro = new Carro(4, "AFDG7W8", "Gol", 2003, 290.00, 37000.0, StatusVeiculo.DISPONIVEL);
        Van van = new Van(15, "ADF56G", "Fiat", 2012, 312.00, 24000.0, StatusVeiculo.DISPONIVEL);
        
        Basico a1 = new Basico("Aléxia", 5, 1000.00, StatusAluguel.ATIVO);
        Executivo a2 = new Executivo("Kaua", 5, 2000.00, StatusAluguel.ATIVO);
        
        int escolha = 0;
        
        while (escolha != 8){
            System.out.println("\n1 - Associar veiculos a um aluguel"
                    + "\n2 - Exibir todos os veiculos cadastrados"
                    + "\n3 - Exibir todos os alugieis cadastrados"
                    + "\n4 - Exibir apenas veiculos disponiveis"
                    + "\n5 - Avaliar objetos que implementam a interface Avaliavel"
                    + "\n6 - Realizar inspeção+"
                    + "\n7 - Remover veiculos em manutenção no sitema+"
                    + "\n8 - Sair do sistema");
            escolha = sc.nextInt();
            
            switch (escolha){
                case(1):
                    aa.associarVeiculoAluguel(cliente, van);
                
                case(2):
                    aa.veiculosCadastrados();
                    
                case(3):
                    aa.alugueisCadastrados();
                    
                case(4):
                    aa.veiculosDisponiveis();
                    
                case(5):
                    aa.avaliar();
                    
                case(6):
                    aa.inspecionar();
                    
                case(7):
                    aa.removerVeiculosManutencao();
                    
                case(8):
                    System.out.println("Saindo do sistema...");
                    break;                                 
                    
            }
        }
    }
    
}

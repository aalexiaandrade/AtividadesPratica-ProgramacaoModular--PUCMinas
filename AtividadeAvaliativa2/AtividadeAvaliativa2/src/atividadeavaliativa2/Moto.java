/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package atividadeavaliativa2;

/**
 *
 * @author 1538464
 */
public class Moto extends Veiculo implements Inspecionavel{
    private int cilindrada;
    // nao avaliação
    //inspecionado

    public Moto(int cilindrada, String placa, String modelo, int anoFabricacao, double valorDiaria, double quilometragem, StatusVeiculo status) {
        super(placa, modelo, anoFabricacao, valorDiaria, quilometragem, status);
        this.cilindrada = cilindrada;
    }

    public int getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(int cilindrada) {
        this.cilindrada = cilindrada;
    }
    
    @Override
    public abstract void realizarInspecao(){
        
    }
    
    @Override
    public void exibirDetalhes(){
        System.out.println("Modelo: " + super.getModelo() +
                "\n Placa: " + super.getPlaca()+
                "\n Ano: " + super.getAnoFabricacao() +
                "\n Cilindrada: " + getCilindrada()+
                "\n Valor Diaria: " + super.getValorDiaria()+
                "\n Status: " + super.getStatus());
    }
    
    @Override
    public boolean possuiSeguroEspecial(){
        return true;
    }
}

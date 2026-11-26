/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package atividadeavaliativa2;

/**
 *
 * @author 1538464
 */
public class Van extends Veiculo implements Avaliavel, Inspecionavel{
    private int quant_max_passageiros;
    //avaliação
    //inspecionado

    public Van(int quant_max_passageiros, String placa, String modelo, int anoFabricacao, double valorDiaria, double quilometragem, StatusVeiculo status) {
        super(placa, modelo, anoFabricacao, valorDiaria, quilometragem, status);
        this.quant_max_passageiros = quant_max_passageiros;
    }

    public int getQuant_max_passageiros() {
        return quant_max_passageiros;
    }

    public void setQuant_max_passageiros(int quant_max_passageiros) {
        this.quant_max_passageiros = quant_max_passageiros;
    }
    
    @Override
    public abstract void realizarInspecao();
    
    @Override
    public abstract void avaliar(int nota);
    
    @Override
    public void exibirDetalhes(){
        System.out.println("Modelo: " + super.getModelo() +
                "\n Placa: " + super.getPlaca()+
                "\n Ano: " + super.getAnoFabricacao() +
                "\n Passageiros: " + getQuant_max_passageiros()+
                "\n Valor Diaria: " + super.getValorDiaria()+
                "\n Status: " + super.getStatus());
    }
    
    @Override
    public boolean possuiSeguroEspecial(){
        return true;
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package atividadeavaliativa2;

/**
 *
 * @author 1538464
 */
public class Carro extends Veiculo implements Avaliavel{
    private int quant_portas;
    // avaliação
    // não inspeção

    public Carro(int quant_portas, String placa, String modelo, int anoFabricacao, double valorDiaria, double quilometragem, StatusVeiculo status) {
        super(placa, modelo, anoFabricacao, valorDiaria, quilometragem, status);
        this.quant_portas = quant_portas;
    }

    public int getQuant_portas() {
        return quant_portas;
    }

    public void setQuant_portas(int quant_portas) {
        this.quant_portas = quant_portas;
    }
    
    
    @Override
    public void avaliar(int nota){
    
    }
    
    @Override
    public void exibirDetalhes(){
        System.out.println("Modelo: " + super.getModelo() +
                "\n Placa: " + super.getPlaca()+
                "\n Ano: " + super.getAnoFabricacao() +
                "\n Portas: " + getQuant_portas()+
                "\n Valor Diaria: " + super.getValorDiaria()+
                "\n Status: " + super.getStatus());
    }
    
    @Override
    public boolean possuiSeguroEspecial(){
        return true;
    }
}

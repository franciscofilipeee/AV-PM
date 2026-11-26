/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 1639299
 */
public class Moto extends Veiculo implements VeiculoInspecionavel {
    public Moto(String placa, String modelo, int anoFabricacao, double valorDiaria, double quilometragem, StatusVeiculo status, int cilindrada, boolean inspecionado) {
        super(placa, modelo, anoFabricacao, valorDiaria, quilometragem, status);
        this.cilindrada = cilindrada;
        this.inspecionado = inspecionado;
    }
    
    private int cilindrada;
    
    private Alugado alugado;
    
    private boolean inspecionado;
    
    public int getCilindrada() {
        return this.cilindrada;
    }
    
    public void setCilindrada(int cilindrada) {
        this.cilindrada = cilindrada;
    }
    
    public Alugado getAlugado() {
        return this.alugado;
    }
    
    public void setAlugado(Alugado alugado) {
        this.alugado = alugado;
    }
    
    public boolean getInspecionado() {
        return this.inspecionado;
    }
    
    public void setInspecionado(boolean inspecionado) {
        this.inspecionado = inspecionado;
    }
    
    @Override
    public void inspecionar() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void exibirDetalhes() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean possuiSeguroEspecial() {
        return alugado.getTipo() == AluguelEnum.PREMIUM || alugado.getTipo() == AluguelEnum.EXECUTIVO;
    }
}

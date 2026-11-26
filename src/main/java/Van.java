/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 1639299
 */
public final class Van extends Veiculo implements VeiculoInspecionavel, Avaliavel{
    public Van(String placa, String modelo, int anoFabricacao, double valorDiaria, double quilometragem, StatusVeiculo status, int qtdMaxPassageiros) {
        super(placa, modelo, anoFabricacao, valorDiaria, quilometragem, status);
        this.setQtdMaxPassageiros(qtdMaxPassageiros);
    }
     
    private int qtdMaxPassageiros;
    
    private int avaliacao;
    
    private Alugado alugado;
    
    private boolean inspecionado;

    public int getQtdMaxPassageiros() {
        return this.qtdMaxPassageiros;
    }
    
    public void setQtdMaxPassageiros(int qtdMaxPassageiros) {
        this.qtdMaxPassageiros = qtdMaxPassageiros;
    }
    
    public int getAvaliacao() {
        return this.avaliacao;
    }
    
    public void setAvaliacao(int avaliacao) {
        this.avaliacao = avaliacao;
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
    public void exibirDetalhes() {
        
    }
    
    @Override
    public boolean possuiSeguroEspecial() {
        return alugado.getTipo() == AluguelEnum.PREMIUM || alugado.getTipo() == AluguelEnum.EXECUTIVO;
    }

    @Override
    public void avaliar(int avaliacao) {
        if (avaliacao < 0 && avaliacao > 10)
            throw new IllegalArgumentException("A avaliação necessariamente precisa ser de 0 a 10.");
        
        this.setAvaliacao(avaliacao);
    }

    @Override
    public void inspecionar() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}

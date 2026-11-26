/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 1639299
 */
public final class Carro extends Veiculo implements Avaliavel {
    public Carro(String placa, String modelo, int anoFabricacao, double valorDiaria, double quilometragem, StatusVeiculo status, int qtdPortas) {
        super(placa, modelo, anoFabricacao, valorDiaria, quilometragem, status);
        this.qtdPortas = qtdPortas;
        this.avaliacao = 0;        
    }
    
    private int qtdPortas;
    
    private int avaliacao;
    
    private Alugado alugado;
    
    public int getQtdPortas() {
        return this.qtdPortas;
    }
    
    public void setQtdPortas(int qtdPortas) {
        this.qtdPortas = qtdPortas;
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

    @Override
    public void avaliar(int avaliacao) {
        if (avaliacao < 0 && avaliacao > 10)
            throw new IllegalArgumentException("A avaliação necessariamente precisa ser de 0 a 10.");
        
        this.setAvaliacao(avaliacao);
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

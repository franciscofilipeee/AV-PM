
import java.util.List;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 1639299
 */
public final class Alugado extends Aluguel {
    public Alugado(String nomeCliente, int quantidadeDias, double valorTotal, StatusAluguel status, AluguelEnum tipo, List<Veiculo> veiculos) {
        super(nomeCliente, quantidadeDias, valorTotal, status, tipo);
        
    }

    private List<Veiculo> veiculos;
    
    public List<Veiculo> getVeiculos() {
        return this.veiculos;
    }
    
    public void setVeiculos(List<Veiculo> veiculos) {
        this.veiculos = veiculos;
    }
    
    @Override
    public void exibirDetalhes() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean possuiSeguroIncluso() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}

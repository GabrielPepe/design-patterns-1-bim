package questao02;

public class MeioDePagamentoCredito extends MeioDePagamento {
    @Override
    public ProcessadorPagamento criarProcessador() {
        return new ProcessadorCartaoCredito();
    }
    
}

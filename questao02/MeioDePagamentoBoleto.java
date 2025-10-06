package questao02;

public class MeioDePagamentoBoleto extends MeioDePagamento {
    @Override
    public ProcessadorPagamento criarProcessador() {
        return new ProcessadorBoleto();
    }
    
}

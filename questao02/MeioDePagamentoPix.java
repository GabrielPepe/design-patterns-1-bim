package questao02;

public class MeioDePagamentoPix  extends MeioDePagamento {
    @Override
    public ProcessadorPagamento criarProcessador() {
        return new ProcessadorPix();
    }
    
}

package questao02;

public class ProcessadorPix implements ProcessadorPagamento {
    @Override
    public void processar(double valor) {
        System.out.println("Processando pagamento com Pix no valor de: R$" + valor);
    }

}

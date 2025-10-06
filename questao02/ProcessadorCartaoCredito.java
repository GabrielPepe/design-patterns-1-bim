package questao02;

public class ProcessadorCartaoCredito implements ProcessadorPagamento {
    @Override
    public void processar(double valor) {
        System.out.println("Processando pagamento com cartão de crédito no valor de: R$" + valor);
    }
    
}

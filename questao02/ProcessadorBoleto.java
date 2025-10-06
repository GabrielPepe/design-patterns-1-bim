package questao02;

public class ProcessadorBoleto implements ProcessadorPagamento {
    @Override
    public void processar(double valor) {
        System.out.println("Processando pagamento com boleto no valor de: R$" + valor);
    }
    
}

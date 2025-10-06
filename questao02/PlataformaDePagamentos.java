package questao02;

public class PlataformaDePagamentos {
    public static void main(String[] args) {
        MeioDePagamento meioCredito = new MeioDePagamentoCredito();
        meioCredito.executarPagamento(150.00);

        MeioDePagamento meioBoleto = new MeioDePagamentoBoleto();
        meioBoleto.executarPagamento(200.00);

        MeioDePagamento meioPix = new MeioDePagamentoPix();
        meioPix.executarPagamento(100.00);
    }
}

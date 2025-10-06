package questao02;

// Classe abstrata representando o meio de pagamento
public abstract class MeioDePagamento {
    public abstract ProcessadorPagamento criarProcessador();

    public void executarPagamento(double valor) {
        ProcessadorPagamento processador = criarProcessador();
        processador.processar(valor);
    }
}

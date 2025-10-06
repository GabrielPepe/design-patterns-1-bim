package questao04;

public class RelatorioBase implements Relatorio {
    @Override
    public String gerar() {
        return "Conteúdo do relatório base: Lista de Pedidos.";
    }
}

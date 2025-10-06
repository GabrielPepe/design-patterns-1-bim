package questao04;

public class EstatisticasDecorator extends RelatorioDecorator {
    public EstatisticasDecorator(Relatorio relatorio) {
        super(relatorio);
    }

    @Override
    public String gerar() {
        String relatorioBase = super.gerar(); // 1. Pega o conteúdo do objeto decorado
        return relatorioBase + adicionarEstatisticas();
    }

    private String adicionarEstatisticas() {
        return "\nEstatísticas adicionais: Total de Pedidos, Média de Valor dos Pedidos.";
    }
}

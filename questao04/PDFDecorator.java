package questao04;

public class PDFDecorator extends RelatorioDecorator {
    public PDFDecorator(Relatorio relatorio) {
        super(relatorio);
    }

    @Override
    public String gerar() {
        String relatorioBase = super.gerar();
        return relatorioBase + exportarParaPDF();
    }
    private String exportarParaPDF() {
        // Lógica para formatar e exportar para PDF...
        return "\n** Exportando relatório para o formato PDF **";
    }
}

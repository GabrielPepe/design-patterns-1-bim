package questao04;

public class SistemaDePedidos {
    public static void main(String[] args) {
        // 1. Criando um relatório simples, sem decorações
        Relatorio relatorioSimples = new RelatorioBase();
        System.out.println("--- Relatório Simples ---");
        System.out.println(relatorioSimples.gerar());

        System.out.println("\n============================================\n");

        // 2. Criando um relatório base e decorando-o com a funcionalidade de PDF
        Relatorio relatorioComPDF = new PDFDecorator(new RelatorioBase());
        System.out.println("--- Relatório com Exportação PDF ---");
        System.out.println(relatorioComPDF.gerar());
        
        System.out.println("\n============================================\n");
        
        // 3. Criando um relatório completo, com estatísticas e PDF
        // Note como "envolvemos" um decorator com outro
        Relatorio relatorioCompleto = new PDFDecorator(new EstatisticasDecorator(new RelatorioBase()));
        System.out.println("--- Relatório Completo (Estatísticas + PDF) ---");
        System.out.println(relatorioCompleto.gerar());
    }
}

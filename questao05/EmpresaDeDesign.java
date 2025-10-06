package questao05;

public class EmpresaDeDesign {
    public static void main(String[] args) {
        GerenciadorDeModelos gerenciador = new GerenciadorDeModelos();

        // 1. Gerar um currículo para a Ana
        Curriculo curriculoAna = (Curriculo) gerenciador.obterCopia("CURRICULO_PADRAO");
        curriculoAna.setNomeCandidato("Ana Silva");
        curriculoAna.setLogotipo("LOGO_DA_ANA");
        curriculoAna.setCor("Roxo");
        
        // 2. Gerar outro currículo para o João, a partir do mesmo protótipo
        Curriculo curriculoJoao = (Curriculo) gerenciador.obterCopia("CURRICULO_PADRAO");
        curriculoJoao.setNomeCandidato("João Costa");
        // Fonte do João permanece a padrão do modelo

        // 3. Gerar uma proposta comercial
        PropostaComercial proposta = (PropostaComercial) gerenciador.obterCopia("PROPOSTA_PADRAO");
        proposta.setNomeCliente("Startup Y");
        proposta.setCor("Laranja");

        // 4. Exibir os documentos personalizados
        curriculoAna.exibir();
        System.out.println("----------------------------------------");
        curriculoJoao.exibir();
        System.out.println("----------------------------------------");
        proposta.exibir();
    }
}

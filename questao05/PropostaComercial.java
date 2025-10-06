package questao05;

public class PropostaComercial extends Documento {
    private String nomeCliente;

    public PropostaComercial() {
        // Valores padrão do modelo
        this.cor = "Verde";
        this.fonte = "Arial";
        this.logotipo = "LOGO_EMPRESA_X";
    }
    
    private PropostaComercial(PropostaComercial proposta) {
        super(proposta);
        this.nomeCliente = proposta.nomeCliente;
    }

    public void setNomeCliente(String nome) { this.nomeCliente = nome; }
    
    @Override
    public void exibir() {
        System.out.println("--- Proposta para: " + nomeCliente + " ---");
        System.out.println("Cor: " + cor + ", Fonte: " + fonte + ", Logo: " + logotipo);
    }

    @Override
    public DocumentoPrototype clonar() {
        return new PropostaComercial(this);
    }
}
package questao05;

public class Curriculo extends Documento {
    private String nomeCandidato;

    public Curriculo() {
        // Valores padrão do modelo
        this.cor = "Azul";
        this.fonte = "Calibri";
        this.logotipo = "LOGO_PADRAO";
    }
    
    // Construtor de cópia
    private Curriculo(Curriculo curriculo) {
        super(curriculo);
        this.nomeCandidato = curriculo.nomeCandidato;
    }

    public void setNomeCandidato(String nome) { this.nomeCandidato = nome; }

    @Override
    public void exibir() {
        System.out.println("--- Currículo para: " + nomeCandidato + " ---");
        System.out.println("Cor: " + cor + ", Fonte: " + fonte + ", Logo: " + logotipo);
    }
    
    @Override
    public DocumentoPrototype clonar() {
        return new Curriculo(this);
    }
}
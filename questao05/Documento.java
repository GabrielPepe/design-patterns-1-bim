package questao05;

public abstract class Documento implements DocumentoPrototype {
    protected String cor;
    protected String fonte;
    protected String logotipo;

    // Construtor para a subclasse
    public Documento() {}

    // Construtor de cópia, usado pelo método clonar
    public Documento(Documento doc) {
        this.cor = doc.cor;
        this.fonte = doc.fonte;
        this.logotipo = doc.logotipo;
    }

    public void setCor(String cor) { this.cor = cor; }
    public void setFonte(String fonte) { this.fonte = fonte; }
    public void setLogotipo(String logotipo) { this.logotipo = logotipo; }
    
    public abstract void exibir();

    // O método de clonagem será implementado pelas subclasses
    @Override
    public abstract DocumentoPrototype clonar();
}

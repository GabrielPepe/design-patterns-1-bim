package questao03;

public interface TopicoNoticias {
    void registrarLeitor(Leitor leitor);
    void removerLeitor(Leitor leitor);
    void notificarLeitores();
}

package questao03;

import java.util.ArrayList;
import java.util.List;

public class Topico implements TopicoNoticias {
    private List<Leitor> leitores = new ArrayList<>();
    private String nomeDoTopico;
    private String ultimaNoticia;

    public Topico(String nomeDoTopico) {
        this.nomeDoTopico = nomeDoTopico;
    }

    @Override
    public void registrarLeitor(Leitor leitor) {
        leitores.add(leitor);
    }

    @Override
    public void removerLeitor(Leitor leitor) {
        leitores.remove(leitor);
    }

    @Override
    public void notificarLeitores() {
        for (Leitor leitor : leitores) {
            leitor.atualizar(this.nomeDoTopico, this.ultimaNoticia);
        }
    }

    // Método que causa a mudança de estado e dispara as notificações
    public void publicarNovaNoticia(String tituloDaNoticia) {
        this.ultimaNoticia = tituloDaNoticia;
        System.out.println("\n[Publicando no tópico '" + this.nomeDoTopico + "']");
        notificarLeitores();
    }
}
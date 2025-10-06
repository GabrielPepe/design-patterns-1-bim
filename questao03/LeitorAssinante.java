package questao03;

public class LeitorAssinante implements Leitor {
    private String nome;

    public LeitorAssinante(String nome) {
        this.nome = nome;
    }

    @Override
    public void atualizar(String nomeDoTopico, String tituloDaNoticia) {
        System.out.println("Leitor " + nome + " recebeu a notícia '" + tituloDaNoticia + "' do tópico '" + nomeDoTopico + "'");
    }
    
}

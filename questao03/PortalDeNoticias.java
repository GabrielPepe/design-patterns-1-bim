package questao03;

public class PortalDeNoticias {
    public static void main(String[] args) {
        Topico topicoEsportes = new Topico("Esportes");
        Topico topicoTecnologia = new Topico("Tecnologia");

        Leitor leitor1 = new LeitorAssinante("Alice");
        Leitor leitor2 = new LeitorAssinante("Bob");
        Leitor leitor3 = new LeitorAssinante("Charlie");

        topicoEsportes.registrarLeitor(leitor1);
        topicoEsportes.registrarLeitor(leitor2);
        topicoTecnologia.registrarLeitor(leitor2);
        topicoTecnologia.registrarLeitor(leitor3);

        topicoEsportes.publicarNovaNoticia("Time A vence o campeonato!");
        topicoTecnologia.publicarNovaNoticia("Novo smartphone lançado no mercado!");

        topicoEsportes.removerLeitor(leitor2);
        topicoEsportes.publicarNovaNoticia("Jogador X se aposenta!");
    }
}

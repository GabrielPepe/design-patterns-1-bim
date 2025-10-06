package questao05;

import java.util.HashMap;
import java.util.Map;

public class GerenciadorDeModelos {
    private Map<String, DocumentoPrototype> modelos = new HashMap<>();

    public GerenciadorDeModelos() {
        // Carrega os modelos/protótipos iniciais
        modelos.put("CURRICULO_PADRAO", new Curriculo());
        modelos.put("PROPOSTA_PADRAO", new PropostaComercial());
    }

    public DocumentoPrototype obterCopia(String chave) {
        return modelos.get(chave).clonar();
    }
}

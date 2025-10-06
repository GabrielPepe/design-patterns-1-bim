package questao01;

// Concrete Creator 1 - implementa o Factory Method para transporte terrestre
// Subclasse concreta que define qual produto específico será criado
public class TransporteTerrestre extends Transporte {

    // Implementação concreta do Factory Method
    // Cria e retorna o produto específico (CalculadoraFreteTerrestre)
    @Override
    public CalculadoraFrete criarCalculadoraDeFrete() {
        return new CalculadoraFreteTerrestre();
    }
    
}

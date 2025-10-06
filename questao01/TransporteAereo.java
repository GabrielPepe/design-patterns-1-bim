package questao01;

// Concrete Creator 2 - implementa o Factory Method para transporte aéreo
// Subclasse concreta que define qual produto específico será criado
public class TransporteAereo extends Transporte {

    // Implementação concreta do Factory Method
    // Cria e retorna o produto específico (CalculadoraFreteAereo)
    @Override
    public CalculadoraFrete criarCalculadoraDeFrete() {
        return new CalculadoraFreteAereo();
    }
    
}

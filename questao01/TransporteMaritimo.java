package questao01;

// Concrete Creator 3 - implementa o Factory Method para transporte marítimo
// Subclasse concreta que define qual produto específico será criado
public class TransporteMaritimo extends Transporte {
    
    // Implementação concreta do Factory Method
    // Cria e retorna o produto específico (CalculadoraFreteMaritimo)
    @Override
    public CalculadoraFrete criarCalculadoraDeFrete() {
        return new CalculadoraFreteMaritimo();
    }
}

package questao01;

// Interface Product do padrão Factory Method
// Define a interface comum para todos os produtos criados pelas factories
public interface CalculadoraFrete {

    double calcularFrete(double params);
}

// Produto Concreto 1 - implementação específica para transporte terrestre
// Criado pela factory TransporteTerrestre
class CalculadoraFreteTerrestre implements CalculadoraFrete {

    @Override
    public double calcularFrete(double params) {
        // Implementação específica para transporte terrestre
        return params * 0.5;
    }
}

// Produto Concreto 2 - implementação específica para transporte aéreo
// Criado pela factory TransporteAereo
class CalculadoraFreteAereo implements CalculadoraFrete {

    @Override
    public double calcularFrete(double params) {
        return params * 1.5;
    }
}

// Produto Concreto 3 - implementação específica para transporte marítimo
// Criado pela factory TransporteMaritimo
class CalculadoraFreteMaritimo implements CalculadoraFrete {

    @Override
    public double calcularFrete(double params) {
        return params * 0.8;
    }
}
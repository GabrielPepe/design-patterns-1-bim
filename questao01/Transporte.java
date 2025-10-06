package questao01;

// Classe Creator abstrata do padrão Factory Method
// Define a interface comum para criar produtos (CalculadoraFrete)
public abstract class Transporte {

    // Factory Method abstrato - cada subclasse implementará sua própria criação
    // Este é o método que define o padrão Factory Method
    public abstract CalculadoraFrete criarCalculadoraDeFrete();

    // Método template que utiliza o Factory Method
    // Demonstra como o Creator usa o produto criado pelo Factory Method
    public double calcularTarifa(double params) {
        CalculadoraFrete calculadora = criarCalculadoraDeFrete();
        return calculadora.calcularFrete(params);
    }
}

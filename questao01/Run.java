package questao01;

// Classe cliente que demonstra o uso do padrão Factory Method
// O cliente trabalha com as abstrações (Transporte) sem conhecer implementações concretas
public class Run {
    public static void main(String args[]) {
        // Criação de diferentes tipos de transporte (Concrete Creators)
        // Cada um implementa o Factory Method de forma específica
        TransporteTerrestre transporteTerrestre = new TransporteTerrestre();
        double tarifaTerrestre = transporteTerrestre.calcularTarifa(100); // distância em quilômetros
        System.out.println("Tarifa de transporte terrestre: " + tarifaTerrestre);

        TransporteAereo transporteAereo = new TransporteAereo();
        double tarifaAerea = transporteAereo.calcularTarifa(100); // peso da carga
        System.out.println("Tarifa de transporte aéreo: " + tarifaAerea);

        TransporteMaritimo transporteMaritimo = new TransporteMaritimo();
        double tarifaMaritima = transporteMaritimo.calcularTarifa(100);
        System.out.println("Tarifa de transporte marítimo: " + tarifaMaritima);
    }
}

public class ProgramaBasFiguras {
    public static void main(String[] args) {
        GerenteDeFiguras gerente = new GerenteDeFiguras();

        gerente.adicionaFigura(new Losango(2, 3));
        gerente.adicionaFigura(new Losango(1, 4));
        gerente.adicionaFigura(new Triangulo(3, 5));

        System.out.println("=== Todas as Figuras ===");
        gerente.imprimirFiguras();

        System.out.println("\n=== Figura com Maior Área ===");
        gerente.imprimeMaiorArea();

        System.out.println("\nMédia das áreas: " + gerente.calcularMediaAreaDeFiguras());
    }
}
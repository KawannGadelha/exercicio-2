import java.util.ArrayList;
import java.util.List;

public class GerenteDeFiguras {
    private List<FiguraGeometrica> figuras;

    public GerenteDeFiguras() {
        figuras = new ArrayList<>();
    }

    public void adicionaFigura(FiguraGeometrica figura) {
        figuras.add(figura);
    }

    public void imprimirFiguras() {
        if (figuras.isEmpty()) {
            System.out.println("Nenhuma figura cadastrada.");
            return;
        }
        for (FiguraGeometrica figura : figuras) {
            figura.imprimir();
        }
    }

    public void imprimeMaiorArea() {
        if (figuras.isEmpty()) {
            System.out.println("Nenhuma figura cadastrada.");
            return;
        }
        FiguraGeometrica maior = figuras.get(0);
        for (FiguraGeometrica figura : figuras) {
            if (figura.calcularArea() > maior.calcularArea()) {
                maior = figura;
            }
        }
        System.out.println("Figura com maior área:");
        maior.imprimir();
    }

    public double calcularMediaAreaDeFiguras() {
        if (figuras.isEmpty()) return 0;
        double soma = 0;
        for (FiguraGeometrica figura : figuras) {
            soma += figura.calcularArea();
        }
        return soma / figuras.size();
    }
}
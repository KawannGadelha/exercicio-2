public class Losango implements FiguraGeometrica {
    private double diagonal1;
    private double diagonal2;
    private String nomeFigura;

    public Losango(double diagonal1, double diagonal2) {
        this.diagonal1 = diagonal1;
        this.diagonal2 = diagonal2;
        this.nomeFigura = "Losango";
    }

    @Override
    public double calcularArea() {
        return (diagonal1 * diagonal2) / 2;
    }

    @Override
    public String getNomeFigura() {
        return nomeFigura;
    }

    @Override
    public void imprimir() {
        System.out.println(getNomeFigura() + " - Área: " + calcularArea());
    }
}
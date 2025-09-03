public class Triangulo implements FiguraGeometrica {
    private double base;
    private double altura;
    private String nomeFigura;

    public Triangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
        this.nomeFigura = "Triângulo";
    }

    @Override
    public double calcularArea() {
        return (base * altura) / 2;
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
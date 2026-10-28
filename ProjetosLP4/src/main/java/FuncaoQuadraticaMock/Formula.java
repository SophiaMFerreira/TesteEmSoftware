package FuncaoQuadraticaMock;

public class Formula implements Matematica{
    public double calcularDelta (double a, double b, double c) {
        return Math.pow(b, 2) - (4 * a * c);
    }
}

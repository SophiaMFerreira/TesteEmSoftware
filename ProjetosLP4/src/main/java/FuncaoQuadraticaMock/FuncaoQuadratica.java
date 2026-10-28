package FuncaoQuadraticaMock;

public class FuncaoQuadratica {
    double a;
    double b;
    double c;

    public FuncaoQuadratica(double a, double b, double c) {
        setA(a);
        setB(b);
        setC(c);
    }

    public double getA() {
        return this.a;
    }

    public void setA(double a) {
        if (a == 0){
            throw new IllegalArgumentException("A variável 'a' não pode ser igual a zero.");
        }
        this.a = a;
    }

    public double getB() {
        return this.b;
    }

    public void setB(double b) {
        this.b = b;
    }

    public double getC() {
        return this.c;
    }

    public void setC(double c) {
        this.c = c;
    }

    public String calcularRaizes (Matematica equacaoDelta) {
        double delta = equacaoDelta.calcularDelta(getA(), getB(), getC());
        String mensagemRaizes = "";

        if (delta < 0) {
            mensagemRaizes = "A função não possui raizes reais";
        } else {
            double raiz1 = (-b + Math.sqrt(delta)) / 2 * a;

            if (delta == 0) {
                mensagemRaizes = "A função possui duas raizes reais iguais a " + raiz1;
            } else {
                double raiz2 = (-b - Math.sqrt(delta)) / 2 * a;

                mensagemRaizes = "A função possui duas raizes reais " + raiz1 + " e " + raiz2;

            }
        }
        return mensagemRaizes;
    }
}


package actividad2;


public class Triangulo extends FiguraGeometrica {
    private Punto punto1;
    private Punto punto2;
    private Punto punto3;

    // Constructor sin parámetros
    public Triangulo() {
        super("Triángulo");
        this.punto1 = new Punto();
        this.punto2 = new Punto();
        this.punto3 = new Punto();
    }

    // Constructor con parámetros (invocando super)
    public Triangulo(String nombre, Punto p1, Punto p2, Punto p3) {
        super(nombre);
        this.punto1 = p1;
        this.punto2 = p2;
        this.punto3 = p3;
    }

    // Getters y Setters
    public Punto getPunto1() { return punto1; }
    public void setPunto1(Punto p1) { this.punto1 = p1; }

    public Punto getPunto2() { return punto2; }
    public void setPunto2(Punto p2) { this.punto2 = p2; }

    public Punto getPunto3() { return punto3; }
    public void setPunto3(Punto p3) { this.punto3 = p3; }

    // Sobrescribir métodos abstractos
    @Override
    public double calcularArea() {
        double a = punto1.getDistancia(punto2);
        double b = punto2.getDistancia(punto3);
        double c = punto3.getDistancia(punto1);
        double s = (a + b + c) / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    @Override
    public boolean esRegular() {
        double a = punto1.getDistancia(punto2);
        double b = punto2.getDistancia(punto3);
        double c = punto3.getDistancia(punto1);
        return a == b && b == c;
    }

    // toString()
    @Override
    public String toString() {
        return "Triángulo: " + getNombre() + " tiene 3 Puntos: " +
                punto1.toString() + ", " +
                punto2.toString() + ", " +
                punto3.toString();
    }
}

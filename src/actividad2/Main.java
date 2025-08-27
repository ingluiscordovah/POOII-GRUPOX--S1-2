
package actividad2;


public class Main {
    public static void main(String[] args) {
        Punto p1 = new Punto(0, 0);
        Punto p2 = new Punto(4, 0);
        Punto p3 = new Punto(2, 3);

        Triangulo t1 = new Triangulo("Triángulo 1", p1, p2, p3);

        SuperficiePlana superficie = new SuperficiePlana();
        superficie.agregarFigura(t1);

        superficie.mostrarAreas();

        System.out.println(t1.toString());
        System.out.println("¿Es regular? " + t1.esRegular());
    }
}


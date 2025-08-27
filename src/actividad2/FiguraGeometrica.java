
package actividad2;


public abstract class FiguraGeometrica {
    protected String nombre;

    public FiguraGeometrica() {
        this.nombre = "Figura Sin Nombre";
    }

    public FiguraGeometrica(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Métodos abstractos
    public abstract double calcularArea();
    public abstract boolean esRegular();
}


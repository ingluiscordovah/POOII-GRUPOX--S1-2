
package actividad2;


import java.util.ArrayList;
import java.util.List;

public class SuperficiePlana {
    private List<FiguraGeometrica> figurasGeometricas;

    public SuperficiePlana() {
        this.figurasGeometricas = new ArrayList<>();
    }

    public void agregarFigura(FiguraGeometrica figura) {
        this.figurasGeometricas.add(figura);
    }

    public void mostrarAreas() {
        for (FiguraGeometrica figura : figurasGeometricas) {
            System.out.println(figura.getNombre() + " → Área: " + figura.calcularArea());
        }
    }
}


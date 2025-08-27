
package actividad2;

public class Punto {
    private int coordenada_x;
    private int coordenada_y;

    // Constructor sin parámetros
    public Punto() {
        this.coordenada_x = 0;
        this.coordenada_y = 0;
    }

    // Constructor con parámetros
    public Punto(int x, int y) {
        this.coordenada_x = x;
        this.coordenada_y = y;
    }

    // Getters y Setters
    public int getCoordenadaX() {
        return coordenada_x;
    }

    public void setCoordenadaX(int x) {
        this.coordenada_x = x;
    }

    public int getCoordenadaY() {
        return coordenada_y;
    }

    public void setCoordenadaY(int y) {
        this.coordenada_y = y;
    }

    // Calcular distancia sin parámetros
    public double getDistancia() {
        return getDistancia(new Punto(0, 0));
    }

    // Calcular distancia a otro punto
    public double getDistancia(Punto otroPunto) {
        int dx = this.coordenada_x - otroPunto.getCoordenadaX();
        int dy = this.coordenada_y - otroPunto.getCoordenadaY();
        return Math.sqrt(dx * dx + dy * dy);
    }

    // toString()
    @Override
    public String toString() {
        return "El punto tiene las siguientes coordenadas: " +
                coordenada_x + "," + coordenada_y;
    }
}


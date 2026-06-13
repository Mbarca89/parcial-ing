package clases;

public class JefeFinal extends Enemigo {
    private int evoluciones;
    private int potenciaSuperpoder;
    private boolean vuela;

    public JefeFinal(int x, int y, int ancho, int alto, String textura, int vida, int energia, int numeroVidas, int capacidadOfensiva) {
        super(x, y, ancho, alto, textura, vida, energia, numeroVidas, capacidadOfensiva);
    }

    public JefeFinal(int x, int y, int ancho, int alto, String textura, int vida, int energia, int numeroVidas, int capacidadOfensiva, int evoluciones, int potenciaSuperpoder, boolean vuela) {
        super(x, y, ancho, alto, textura, vida, energia, numeroVidas, capacidadOfensiva);
        this.evoluciones = evoluciones;
        this.potenciaSuperpoder = potenciaSuperpoder;
        this.vuela = vuela;
    }

    public void evolucionar() {}
    public void lanzarSuperpoder() {}
    public void volar() {}

}
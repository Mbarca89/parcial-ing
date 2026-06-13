package clases;

public class Comida extends ObjetoMovil {
    private int vidaRestaura;
    private int usos;

    public Comida(String nombre) {
        super(nombre);
    }

    public Comida(String nombre, int vidaRestaura, int usos) {
        super(nombre);
        this.vidaRestaura = vidaRestaura;
        this.usos = usos;
    }

    public int getVidaRestaura() {
        return vidaRestaura;
    }

    public void setVidaRestaura(int vidaRestaura) {
        this.vidaRestaura = vidaRestaura;
    }

    public int getUsos() {
        return usos;
    }

    public void setUsos(int usos) {
        this.usos = usos;
    }

    public void consumer (Heroe heroe){}
}
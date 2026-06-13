package clases;

public abstract class Elemento {
    protected int x;
    protected int y;
    protected int ancho;
    protected int alto;
    protected String textura;

    public Elemento() {
    }

    public Elemento(int x, int y, int ancho, int alto, String textura) {
        this.x = x;
        this.y = y;
        this.ancho = ancho;
        this.alto = alto;
        this.textura = textura;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getAncho() {
        return ancho;
    }

    public void setAncho(int ancho) {
        this.ancho = ancho;
    }

    public int getAlto() {
        return alto;
    }

    public void setAlto(int alto) {
        this.alto = alto;
    }

    public String getTextura() {
        return textura;
    }

    public void setTextura(String textura) {
        this.textura = textura;
    }

    public void mover(int x, int y) {
        this.x = x;
        this.y = y;
    }
}
package clases;

public class Enemigo extends Personaje {

    public Enemigo(int x, int y, int ancho, int alto, String textura, int vida, int energia, int numeroVidas, int capacidadOfensiva) {
        super(x, y, ancho, alto, textura, vida, energia, numeroVidas, capacidadOfensiva);
    }

    public PiezaArmadura soltarPieza() {
        return null;
    }
}
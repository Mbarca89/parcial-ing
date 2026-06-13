package clases;

public class Heroe extends Personaje {
    private Mochila mochila;
    private Armadura armadura;

    public Heroe() {
    }

    public Heroe(int x, int y, int ancho, int alto, String textura,
                 int vida, int energia, int numeroVidas, int capacidadOfensiva) {
        super(x, y, ancho, alto, textura, vida, energia, numeroVidas, capacidadOfensiva);
        this.mochila = new Mochila();
    }

    public Mochila getMochila() {
        return mochila;
    }

    public void setMochila(Mochila mochila) {
        this.mochila = mochila;
    }

    public Armadura getArmadura() {
        return armadura;
    }

    public void setArmadura(Armadura armadura) {
        this.armadura = armadura;
    }

    public void atacar(Enemigo enemigo) {
        enemigo.recibirDanio(this.ofensiva);
    }

    public void recogerObjeto(ObjetoMovil objeto) {
        mochila.guardar(objeto);
    }

    public void equiparArmadura(Armadura armadura) {
        this.armadura = armadura;
    }
}

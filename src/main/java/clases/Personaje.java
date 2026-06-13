package clases;

import java.util.ArrayList;
import java.util.List;

public abstract class Personaje extends Elemento {
    protected int vida;
    protected int energia;
    protected int numeroVidas;
    protected int ofensiva;
    protected List<String> habilidadesNormales = new ArrayList<>();
    protected List<String> habilidadesEspeciales = new ArrayList<>();

    public Personaje() {
    }

    public Personaje(int x, int y, int ancho, int alto, String textura,
                     int vida, int energia, int numeroVidas, int capacidadOfensiva) {
        super(x, y, ancho, alto, textura);
        this.vida = vida;
        this.energia = energia;
        this.numeroVidas = numeroVidas;
        this.ofensiva = capacidadOfensiva;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public int getEnergia() {
        return energia;
    }

    public void setEnergia(int energia) {
        this.energia = energia;
    }

    public int getNumeroVidas() {
        return numeroVidas;
    }

    public void setNumeroVidas(int numeroVidas) {
        this.numeroVidas = numeroVidas;
    }

    public int getOfensiva() {
        return ofensiva;
    }

    public void setOfensiva(int ofensiva) {
        this.ofensiva = ofensiva;
    }

    public List<String> getHabilidadesNormales() {
        return habilidadesNormales;
    }

    public void setHabilidadesNormales(List<String> habilidadesNormales) {
        this.habilidadesNormales = habilidadesNormales;
    }

    public List<String> getHabilidadesEspeciales() {
        return habilidadesEspeciales;
    }

    public void setHabilidadesEspeciales(List<String> habilidadesEspeciales) {
        this.habilidadesEspeciales = habilidadesEspeciales;
    }

    public void caminar() {}
    public void correr() {}
    public void saltar() {}
    public void disparar() {}

    public void recibirDanio(int danio) {
        vida -= danio;
        if (vida <= 0) {
            vida = 0;
            mover(-1, -1);
        }
    }

    public boolean estaMuerto() {
        return vida <= 0;
    }
}
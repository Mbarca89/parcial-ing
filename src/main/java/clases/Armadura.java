package clases;

import java.util.List;

public class Armadura {
    private int duracion;
    private Casco casco;
    private List<Bracero> braceros;
    private List<CubrePierna> cubrePiernas;

    public Armadura() {
    }

    public Armadura(int duracion, Casco casco, List<Bracero> braceros, List<CubrePierna> cubrePiernas) {
        this.duracion = duracion;
        this.casco = casco;
        this.braceros = braceros;
        this.cubrePiernas = cubrePiernas;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public Casco getCasco() {
        return casco;
    }

    public void setCasco(Casco casco) {
        this.casco = casco;
    }

    public List<Bracero> getBraceros() {
        return braceros;
    }

    public void setBraceros(List<Bracero> braceros) {
        this.braceros = braceros;
    }

    public List<CubrePierna> getCubrePiernas() {
        return cubrePiernas;
    }

    public void setCubrePiernas(List<CubrePierna> cubrePiernas) {
        this.cubrePiernas = cubrePiernas;
    }

    public void equiparPieza(PiezaArmadura pieza){};

    public void destruir(){}

}

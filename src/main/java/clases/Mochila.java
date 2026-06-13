package clases;

import java.util.ArrayList;
import java.util.List;

public class Mochila {
    private int capacidad = 3;
    private List<ObjetoMovil> objetos = new ArrayList<>();

    public Mochila() {
    }

    public Mochila(int capacidad, List<ObjetoMovil> objetos) {
        this.capacidad = capacidad;
        this.objetos = objetos;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public List<ObjetoMovil> getObjetos() {
        return objetos;
    }

    public void setObjetos(List<ObjetoMovil> objetos) {
        this.objetos = objetos;
    }

    public boolean guardar(ObjetoMovil objeto) {
        if (objetos.size() >= capacidad) {
            return false;
        }

        objetos.add(objeto);
        return true;
    }

    public void usar (ObjetoMovil objeto) {}

    public void tirar (ObjetoMovil objeto) {}

    public void ampliarCapacidad(int capacidad) {
        if (capacidad > this.capacidad) {
            this.capacidad = capacidad;
        }
    }

    public int cantidadObjetos() {
        return objetos.size();
    }

    public boolean estaLlena() {
        return objetos.size() >= capacidad;
    }
}

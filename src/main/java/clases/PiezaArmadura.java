package clases;

public abstract class PiezaArmadura {
    private int duracion;
    private int resistencia;

    public PiezaArmadura() {
    }

    public PiezaArmadura(int duracion, int resistencia) {
        this.duracion = duracion;
        this.resistencia = resistencia;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public int getResistencia() {
        return resistencia;
    }

    public void setResistencia(int resistencia) {
        this.resistencia = resistencia;
    }
}

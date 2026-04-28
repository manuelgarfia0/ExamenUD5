package mando;

import exception.ModeloException;
import interfaces.ControlVolumen;

public class MandoTelevision extends Mando implements ControlVolumen {

    private int volumen = 0;
    private int canal = 1;

    public MandoTelevision(String modelo, double precio) throws ModeloException {
        super(modelo, precio);
    }

    public int getVolumen() {
        return volumen;
    }

    public int getCanal() {
        return canal;
    }

    public void setCanal(int canal) {
        if (canal > 0) this.canal = canal;
    }

    public void subirCanal() {
        canal++;
    }

    public void bajarCanal() {
        if (canal > 1) canal--;
    }

    @Override
    public void subirVolumen() {
        volumen += 5;
    }

    @Override
    public void bajarVolumen() {
        if (volumen >= 5) volumen -= 5;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Tipo: TV" +
                ", Canal: " + canal +
                ", Volumen: " + volumen;
    }
}
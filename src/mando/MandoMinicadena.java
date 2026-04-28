package mando;

import exception.ModeloException;
import interfaces.ControlVolumen;

public class MandoMinicadena extends Mando implements ControlVolumen {

    private int volumen = 0;

    public MandoMinicadena(String modelo, double precio) throws ModeloException {
        super(modelo, precio);
    }

    public int getVolumen() {
        return volumen;
    }

    @Override
    public void subirVolumen() {
        volumen += 10;
    }

    @Override
    public void bajarVolumen() {
        if (volumen >= 10) volumen -= 10;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Tipo: Minicadena" +
                ", Volumen: " + volumen;
    }
}
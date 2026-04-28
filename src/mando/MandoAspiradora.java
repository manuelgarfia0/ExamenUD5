package mando;

import exception.ModeloException;
import interfaces.ControlVelocidad;

public class MandoAspiradora extends Mando implements ControlVelocidad {

    private int velocidad = 0; // max 3

    public MandoAspiradora(String modelo, double precio) throws ModeloException {
        super(modelo, precio);
    }

    public int getVelocidad() {
        return velocidad;
    }

    @Override
    public void subirVelocidad() {
        if (velocidad < 3) {
            velocidad++;
        } else {
            throw new IllegalArgumentException("Velocidad máxima alcanzada (3)");
        }
    }

    @Override
    public void bajarVelocidad() {
        if (velocidad > 0) velocidad--;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Tipo: Aspiradora" +
                ", Velocidad: " + velocidad;
    }
}
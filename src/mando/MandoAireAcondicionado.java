package mando;

import exception.ModeloException;
import interfaces.ControlVelocidad;

public class MandoAireAcondicionado extends Mando implements ControlVelocidad {

    public enum Modo {FRIO, CALOR}

    private Modo modo = Modo.FRIO;
    private int temperatura;
    private int velocidad = 0; // max 5

    public MandoAireAcondicionado(String modelo, double precio, int temperatura) throws ModeloException {
        super(modelo, precio);
        this.temperatura = temperatura;
    }

    public Modo getModo() {
        return modo;
    }

    public int getTemperatura() {
        return temperatura;
    }

    public int getVelocidad() {
        return velocidad;
    }

    public void cambiarModo() {
        modo = (modo == Modo.FRIO) ? Modo.CALOR : Modo.FRIO;
    }

    public void subirTemperatura() {
        temperatura++;
    }

    public void bajarTemperatura() {
        temperatura--;
    }

    @Override
    public void subirVelocidad() {
        if (velocidad < 5) {
            velocidad++;
        } else {
            throw new IllegalArgumentException("Velocidad máxima alcanzada (5)");
        }
    }

    @Override
    public void bajarVelocidad() {
        if (velocidad > 0) velocidad--;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Tipo: Aire Acondicionado" +
                ", Modo: " + modo +
                ", Temperatura: " + temperatura +
                ", Velocidad: " + velocidad;
    }
}
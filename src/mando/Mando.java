package mando;

import exception.ModeloException;

/**
 * Clase base para todos los mandos
 */
public abstract class Mando implements Comparable<Mando> {

    private String modelo;
    private double precio;
    private boolean encendido;

    public Mando(String modelo, double precio) throws ModeloException {
        if (modelo == null || modelo.isEmpty()) {
            throw new ModeloException("Modelo inválido");
        }
        this.modelo = modelo;
        this.precio = precio;
        this.encendido = false;
    }

    public String getModelo() {
        return modelo;
    }

    public double getPrecio() {
        return precio;
    }

    public boolean isEncendido() {
        return encendido;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void encender() {
        this.encendido = true;
    }

    public void apagar() {
        this.encendido = false;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Mando)) return false;
        Mando m = (Mando) o;
        return this.modelo.equalsIgnoreCase(m.modelo);
    }

    @Override
    public int compareTo(Mando m) {
        return this.modelo.compareToIgnoreCase(m.modelo);
    }

    @Override
    public String toString() {
        return "Modelo: " + modelo +
                ", Precio: " + precio +
                ", Encendido: " + encendido;
    }
}
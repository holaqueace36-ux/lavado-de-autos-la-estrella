package modelo;

import java.io.Serializable;

public class Vehiculo implements Serializable {
    private String placa;
    private String tipo; // "Automóvil" o "Camioneta"

    public Vehiculo(String placa, String tipo) {
        this.placa = placa;
        this.tipo = tipo;
    }

    public String getPlaca() { return placa; }
    public String getTipo() { return tipo; }


    public String toString() {
        return placa + " - " + tipo;
    }
}

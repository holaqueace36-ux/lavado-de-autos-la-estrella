package modelo;

import java.io.Serializable;

public class Tarifa implements Serializable {
    private int idTarifa;
    private String descripcion;
    private double valor;

    public Tarifa(int idTarifa, String descripcion, double valor) {
        this.idTarifa = idTarifa;
        this.descripcion = descripcion;
        this.valor = valor;
    }

    public int getIdTarifa() { return idTarifa; }
    public String getDescripcion() { return descripcion; }
    public double getValor() { return valor; }

    public void setValor(double valor) { this.valor = valor; }


    public String toString() {
        return descripcion + " $" + valor;
    }
}

package modelo;

import java.io.Serializable;

public class Servicio implements Serializable {
    private int idServicio;
    private String nombre;
    private String tipo; // "Lavado Básico" o "Lavado Especial"
    private Tarifa tarifa;

    public Servicio(int idServicio, String nombre, String tipo, Tarifa tarifa) {
        this.idServicio = idServicio;
        this.nombre = nombre;
        this.tipo = tipo;
        this.tarifa = tarifa;
    }

    public int getIdServicio() { return idServicio; }
    public String getNombre() { return nombre; }
    public String getTipo() { return tipo; }
    public Tarifa getTarifa() { return tarifa; }

    public double calcularCosto(String tipoVehiculo) {
        double base = tarifa.getValor();
        if (tipoVehiculo == null) return base;
        if (tipoVehiculo.equalsIgnoreCase("Camioneta")) {
            return base * 1.2;
        }
        return base;
    }


    public String toString() {
        return nombre + " (" + tipo + ")";
    }
}

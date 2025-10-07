package controlador;

import modelo.Produccion;
import modelo.RegistroServicio;

import java.util.Date;
import java.util.List;

public class ControlProduccion {
    private Produccion produccion;

    public ControlProduccion(Produccion produccion) {
        this.produccion = produccion;
    }

    public String resumenGeneral() {
        StringBuilder sb = new StringBuilder();
        sb.append("Total servicios: ").append(produccion.getCantidadServicios()).append("\n");
        sb.append("Total generado: $").append(String.format("%.2f", produccion.calcularTotalGenerado())).append("\n");
        return sb.toString();
    }

    public List<RegistroServicio> obtenerPorRango(Date inicio, Date fin) {
        return produccion.filtrarPorRango(inicio, fin);
    }
}

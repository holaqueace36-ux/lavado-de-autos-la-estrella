package modelo;

import java.io.Serializable;
import java.util.Date;

public class RegistroServicio implements Serializable {
    private int idRegistro;
    private Date fecha;
    private double costo;
    private Funcionario funcionario;
    private Servicio servicio;
    private Vehiculo vehiculo;

    public RegistroServicio(int idRegistro, Date fecha, Funcionario funcionario,
                            Servicio servicio, Vehiculo vehiculo) {
        this.idRegistro = idRegistro;
        this.fecha = fecha;
        this.funcionario = funcionario;
        this.servicio = servicio;
        this.vehiculo = vehiculo;
        this.costo = servicio.calcularCosto(vehiculo.getTipo());
    }

    public int getIdRegistro() { return idRegistro; }
    public Date getFecha() { return fecha; }
    public double getCosto() { return costo; }
    public Funcionario getFuncionario() { return funcionario; }
    public Servicio getServicio() { return servicio; }
    public Vehiculo getVehiculo() { return vehiculo; }

    public String toString() {
        return String.format("[%d] %tF %s - %s - $%.2f",
                idRegistro, fecha, funcionario.getNombre(), servicio.getNombre(), costo);
    }
}

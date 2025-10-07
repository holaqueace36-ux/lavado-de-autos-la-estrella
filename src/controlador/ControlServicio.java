package controlador;

import modelo.*;

import java.util.Date;
import java.util.concurrent.atomic.AtomicInteger;

public class ControlServicio {
    private Produccion produccion;
    private final AtomicInteger nextId = new AtomicInteger(1);

    public ControlServicio(Produccion produccion) {
        this.produccion = produccion;
    }

    public RegistroServicio registrarServicio(Funcionario funcionario, Servicio servicio, Vehiculo vehiculo) {
        int id = nextId.getAndIncrement();
        RegistroServicio registro = new RegistroServicio(id, new Date(), funcionario, servicio, vehiculo);
        produccion.agregarRegistro(registro);
        return registro;
    }

    public Produccion getProduccion() { return produccion; }
}

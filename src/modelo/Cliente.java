package modelo;

import java.io.Serializable;

public class Cliente implements Serializable {
    private int idCliente;
    private String nombre;
    private String telefono;

    public Cliente(int idCliente, String nombre, String telefono) {
        this.idCliente = idCliente;
        this.nombre = nombre;
        this.telefono = telefono;
    }

    public int getIdCliente() { return idCliente; }
    public String getNombre() { return nombre; }
    public String getTelefono() { return telefono; }


    public String toString() {
        return nombre + " (" + telefono + ")";
    }
}

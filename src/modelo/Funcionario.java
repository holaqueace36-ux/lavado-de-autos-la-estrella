package modelo;

import java.io.Serializable;

public class Funcionario implements Serializable {
    private int idFuncionario;
    private String nombre;
    private String cargo;

    public Funcionario(int idFuncionario, String nombre, String cargo) {
        this.idFuncionario = idFuncionario;
        this.nombre = nombre;
        this.cargo = cargo;
    }

    public int getIdFuncionario() { return idFuncionario; }
    public String getNombre() { return nombre; }
    public String getCargo() { return cargo; }


    public String toString() {
        return nombre + " (" + cargo + ")";
    }
}

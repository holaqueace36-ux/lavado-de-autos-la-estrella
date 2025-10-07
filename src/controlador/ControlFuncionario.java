package controlador;

import modelo.Funcionario;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ControlFuncionario {
    private final List<Funcionario> funcionarios = new ArrayList<>();
    private final String ruta = "data/funcionarios.dat";

    public ControlFuncionario() {

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ruta))) {
            Object obj = ois.readObject();
            if (obj instanceof List) {
                funcionarios.addAll((List<Funcionario>) obj);
            }
        } catch (Exception e) {

        }
    }

    public void agregarFuncionario(Funcionario f) {
        funcionarios.add(f);
        guardar();
    }

    public List<Funcionario> listar() {
        return new ArrayList<>(funcionarios);
    }

    private void guardar() {
        try {
            new java.io.File("data").mkdirs();
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ruta))) {
                oos.writeObject(funcionarios);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

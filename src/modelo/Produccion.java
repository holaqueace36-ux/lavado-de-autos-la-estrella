package modelo;

import java.io.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

public class Produccion implements Serializable {
    private final List<RegistroServicio> registros = new ArrayList<>();

    public void agregarRegistro(RegistroServicio r) {
        registros.add(r);
    }

    public List<RegistroServicio> getRegistros() {
        return new ArrayList<>(registros);
    }

    public double calcularTotalGenerado() {
        return registros.stream().mapToDouble(RegistroServicio::getCosto).sum();
    }

    public int getCantidadServicios() {
        return registros.size();
    }

    public List<RegistroServicio> filtrarPorRango(Date inicio, Date fin) {
        return registros.stream()
                .filter(r -> !r.getFecha().before(inicio) && !r.getFecha().after(fin))
                .collect(Collectors.toList());
    }


    public void guardarEnFichero(String ruta) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ruta))) {
            oos.writeObject(this);
        }
    }

    public static Produccion cargarDesdeFichero(String ruta) throws IOException, ClassNotFoundException {
        File f = new File(ruta);
        if (!f.exists()) return new Produccion();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            return (Produccion) ois.readObject();
        }
    }
}

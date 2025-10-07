package vista;

import controlador.*;
import modelo.*;

import javax.swing.*;
import java.awt.*;

/**
 * Ventana principal que monta la vista y los controladores.
 */
public class VentanaPrincipal extends JFrame {
    private ControlServicio controlServicio;
    private ControlProduccion controlProduccion;
    private ControlFuncionario controlFuncionario;

    public VentanaPrincipal() {
        super("Centro de Lavado - Las Estrella");
        initApp();
    }

    private void initApp() {
        Produccion produccion = new Produccion();
        controlServicio = new ControlServicio(produccion);
        controlProduccion = new ControlProduccion(produccion);
        controlFuncionario = new ControlFuncionario();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);


        JTabbedPane tabs = new JTabbedPane();
        FormRegistroServicio form = new FormRegistroServicio(controlServicio, controlFuncionario);
        AdminPanel admin = new AdminPanel(controlFuncionario);

        tabs.addTab("Registrar Servicio", form);
        tabs.addTab("Administración", admin);

        add(tabs, BorderLayout.CENTER);


        JTextArea taResumen = new JTextArea(4, 40);
        taResumen.setEditable(false);
        JButton btnResumen = new JButton("Mostrar Resumen Producción");
        btnResumen.addActionListener(e -> {
            taResumen.setText(controlProduccion.resumenGeneral());
        });

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.add(btnResumen, BorderLayout.WEST);
        bottom.add(new JScrollPane(taResumen), BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        // Menu
        JMenuBar mb = new JMenuBar();
        JMenu mArchivo = new JMenu("Archivo");
        JMenuItem miSalir = new JMenuItem("Salir");
        miSalir.addActionListener(e -> System.exit(0));
        mArchivo.add(miSalir);
        mb.add(mArchivo);
        setJMenuBar(mb);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal vp = new VentanaPrincipal();
            vp.setVisible(true);
        });
    }
}

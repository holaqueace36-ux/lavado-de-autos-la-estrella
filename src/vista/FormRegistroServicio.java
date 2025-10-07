package vista;

import controlador.ControlServicio;
import controlador.ControlFuncionario;
import modelo.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class FormRegistroServicio extends JPanel {
    private ControlServicio control;
    private ControlFuncionario controlFuncionario;
    private JComboBox<Servicio> cbServicios;
    private JComboBox<String> cbTipoVehiculo;
    private JTextField tfPlaca;
    private JComboBox<Funcionario> cbFuncionario;
    private JButton btnRegistrar;
    private JTextArea taSalida;

    public FormRegistroServicio(ControlServicio control, ControlFuncionario controlFuncionario) {
        this.control = control;
        this.controlFuncionario = controlFuncionario;
        initComponents();
    }

    private void initComponents() {
        setLayout(new BorderLayout(8,8));
        JPanel form = new JPanel(new GridLayout(5,2,6,6));

        cbServicios = new JComboBox<>();
        Tarifa t1 = new Tarifa(1, "Lavado Básico", 15000);
        Tarifa t2 = new Tarifa(2, "Lavado Especial", 30000);
        cbServicios.addItem(new Servicio(1, "Lavado Básico", "Básico", t1));
        cbServicios.addItem(new Servicio(2, "Lavado Especial", "Especial", t2));

        cbTipoVehiculo = new JComboBox<>(new String[] {"Automóvil", "Camioneta"});
        tfPlaca = new JTextField();

        cbFuncionario = new JComboBox<>();
        cargarFuncionarios();

        btnRegistrar = new JButton("Registrar Servicio");
        taSalida = new JTextArea(8,40);
        taSalida.setEditable(false);

        form.add(new JLabel("Servicio:"));
        form.add(cbServicios);
        form.add(new JLabel("Tipo de vehículo:"));
        form.add(cbTipoVehiculo);
        form.add(new JLabel("Placa:"));
        form.add(tfPlaca);
        form.add(new JLabel("Funcionario:"));
        form.add(cbFuncionario);
        form.add(new JLabel()); form.add(btnRegistrar);

        add(form, BorderLayout.NORTH);
        add(new JScrollPane(taSalida), BorderLayout.CENTER);

        btnRegistrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                registrar();
            }
        });
    }

    private void cargarFuncionarios() {
        List<Funcionario> list = controlFuncionario.listar();
        if (list.isEmpty()) {
            // ejemplo por defecto
            controlFuncionario.agregarFuncionario(new Funcionario(1, "Carlos", "Operario"));
            list = controlFuncionario.listar();
        }
        cbFuncionario.removeAllItems();
        for (Funcionario f : list) cbFuncionario.addItem(f);
    }

    private void registrar() {
        try {
            Servicio s = (Servicio) cbServicios.getSelectedItem();
            String tipoVeh = (String) cbTipoVehiculo.getSelectedItem();
            String placa = tfPlaca.getText().trim();
            Funcionario f = (Funcionario) cbFuncionario.getSelectedItem();

            if (s == null || placa.isEmpty() || f == null) {
                JOptionPane.showMessageDialog(this, "Complete todos los campos.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Vehiculo v = new Vehiculo(placa, tipoVeh);

            RegistroServicio reg = control.registrarServicio(f, s, v);

            taSalida.append("Registrado: " + reg.toString() + "\n");
            taSalida.append("Costo calculado: $" + String.format("%.2f", reg.getCosto()) + "\n\n");

            tfPlaca.setText("");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al registrar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}

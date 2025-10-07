package vista;

import controlador.ControlFuncionario;
import modelo.Funcionario;

import javax.swing.*;
import java.awt.*;

public class AdminPanel extends JPanel {
    private ControlFuncionario controlFuncionario;
    private DefaultListModel<Funcionario> listModel;
    private JList<Funcionario> list;

    public AdminPanel(ControlFuncionario controlFuncionario) {
        this.controlFuncionario = controlFuncionario;
        init();
    }

    private void init() {
        setLayout(new BorderLayout(8,8));
        listModel = new DefaultListModel<>();
        list = new JList<>(listModel);
        cargar();

        JPanel form = new JPanel(new GridLayout(1,3,6,6));
        JTextField tfNombre = new JTextField();
        JTextField tfCargo = new JTextField();
        JButton btnAgregar = new JButton("Agregar Funcionario");

        form.add(tfNombre);
        form.add(tfCargo);
        form.add(btnAgregar);

        add(new JScrollPane(list), BorderLayout.CENTER);
        add(form, BorderLayout.SOUTH);

        btnAgregar.addActionListener(e -> {
            String nombre = tfNombre.getText().trim();
            String cargo = tfCargo.getText().trim();
            if (nombre.isEmpty() || cargo.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Complete los campos.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            Funcionario f = new Funcionario((int)(Math.random()*10000), nombre, cargo);
            controlFuncionario.agregarFuncionario(f);
            listModel.addElement(f);
            tfNombre.setText(""); tfCargo.setText("");
        });
    }

    private void cargar() {
        listModel.clear();
        for (Funcionario f : controlFuncionario.listar()) listModel.addElement(f);
    }
}

package Principal;

import javax.swing.*;
import java.awt.*;
import estudiantes.VentanaEstudiantes;
import pilas.VentanaUndo;
import colas.VentanaClientes;
import acceso.VentanaAcceso;

public class VentanaPrincipal extends JFrame {

    public VentanaPrincipal() {

        setTitle("TechSolutions");
        setSize(600,500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5,1,15,15));

        JButton btnEstudiantes = new JButton("Gestión de Estudiantes");
        JButton btnUndo = new JButton("Sistema Undo");
        JButton btnClientes = new JButton("Atención de Clientes");
        JButton btnAcceso = new JButton("Control de Acceso");
        JButton btnSalir = new JButton("Salir");

        panel.add(btnEstudiantes);
        panel.add(btnUndo);
        panel.add(btnClientes);
        panel.add(btnAcceso);
        panel.add(btnSalir);

        add(panel);

        btnEstudiantes.addActionListener(e -> {

            VentanaEstudiantes ventana =
                    new VentanaEstudiantes();

            ventana.setVisible(true);

        });
        btnUndo.addActionListener(e -> {

            VentanaUndo ventana = new VentanaUndo();

            ventana.setVisible(true);

        });
        btnClientes.addActionListener(e -> {

            VentanaClientes ventana = new VentanaClientes();

            ventana.setVisible(true);

        });
        btnAcceso.addActionListener(e -> {

            VentanaAcceso ventana = new VentanaAcceso();

            ventana.setVisible(true);

        });

        btnSalir.addActionListener(e -> System.exit(0));
    }
}
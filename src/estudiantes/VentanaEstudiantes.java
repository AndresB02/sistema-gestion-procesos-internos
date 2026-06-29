package estudiantes;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class VentanaEstudiantes extends JFrame {

    // Componentes gráficos
    private JTextField txtNombre;
    private JTextArea areaEstudiantes;

    private JButton btnAgregar;
    private JButton btnBuscar;
    private JButton btnEliminar;

    // Lista dinámica (Punto 1 del trabajo)
    private ArrayList<Estudiante> estudiantes;

    // Generador simple de ID
    private int contadorId = 1;

    public VentanaEstudiantes() {

        estudiantes = new ArrayList<>();

        setTitle("Gestión de Estudiantes");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        iniciarComponentes();
    }

    private void iniciarComponentes() {

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        // Panel superior
        JPanel panelSuperior = new JPanel();

        JLabel lblNombre = new JLabel("Nombre:");

        txtNombre = new JTextField(20);

        btnAgregar = new JButton("Agregar Estudiante");
        btnBuscar = new JButton("Buscar");
        btnEliminar = new JButton("Eliminar");

        panelSuperior.add(lblNombre);
        panelSuperior.add(txtNombre);
        panelSuperior.add(btnAgregar);
        panelSuperior.add(btnBuscar);
        panelSuperior.add(btnEliminar);

        // Área donde se mostrarán los estudiantes
        areaEstudiantes = new JTextArea();
        areaEstudiantes.setEditable(false);

        JScrollPane scroll = new JScrollPane(areaEstudiantes);

        panel.add(panelSuperior, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        add(panel);

        // Eventos de los botones
        btnAgregar.addActionListener(e -> agregarEstudiante());
        btnBuscar.addActionListener(e -> buscarEstudiante());
        btnEliminar.addActionListener(e -> eliminarEstudiante());
    }

    private void agregarEstudiante() {

        String nombre = txtNombre.getText().trim();

        if (nombre.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Debe ingresar un nombre."
            );

            return;
        }

        Estudiante estudiante =
                new Estudiante(contadorId, nombre);

        estudiantes.add(estudiante);

        contadorId++;

        actualizarLista();

        txtNombre.setText("");
    }

    private void actualizarLista() {

        areaEstudiantes.setText("");

        for (Estudiante estudiante : estudiantes) {

            areaEstudiantes.append(
                    estudiante.toString() + "\n"
            );

        }
    }

    private void buscarEstudiante() {

        String nombre = txtNombre.getText().trim();

        if (nombre.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Ingrese un nombre para buscar."
            );

            return;
        }

        for (Estudiante estudiante : estudiantes) {

            if (estudiante.getNombre()
                    .equalsIgnoreCase(nombre)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Estudiante encontrado:\n\n" +
                                estudiante
                );

                return;
            }
        }

        JOptionPane.showMessageDialog(
                this,
                "Estudiante no encontrado."
        );
    }
    private void eliminarEstudiante() {

        String nombre = txtNombre.getText().trim();

        if(nombre.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Ingrese un nombre para eliminar."
            );

            return;
        }

        for(int i = 0; i < estudiantes.size(); i++) {

            if(estudiantes.get(i)
                    .getNombre()
                    .equalsIgnoreCase(nombre)) {

                estudiantes.remove(i);

                actualizarLista();

                JOptionPane.showMessageDialog(
                        this,
                        "Estudiante eliminado."
                );

                txtNombre.setText("");

                return;
            }
        }

        JOptionPane.showMessageDialog(
                this,
                "Estudiante no encontrado."
        );
    }
}
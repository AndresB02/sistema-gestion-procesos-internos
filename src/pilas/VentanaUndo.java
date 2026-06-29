package pilas;

import javax.swing.*;
import java.awt.*;
import java.util.Stack;

public class VentanaUndo extends JFrame {

    // Componentes gráficos
    private JTextField txtAccion;
    private JTextArea areaHistorial;

    private JButton btnRegistrar;
    private JButton btnDeshacer;

    // Estructura de datos
    private Stack<Accion> acciones;

    public VentanaUndo() {

        acciones = new Stack<>();

        setTitle("Sistema Undo (Pilas)");
        setSize(550, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        iniciarComponentes();
    }

    private void iniciarComponentes() {

        JPanel panelPrincipal = new JPanel(new BorderLayout());

        JPanel panelSuperior = new JPanel();

        JLabel lblAccion = new JLabel("Acción:");

        txtAccion = new JTextField(20);

        btnRegistrar = new JButton("Registrar Acción");
        btnDeshacer = new JButton("Deshacer");

        panelSuperior.add(lblAccion);
        panelSuperior.add(txtAccion);
        panelSuperior.add(btnRegistrar);
        panelSuperior.add(btnDeshacer);

        areaHistorial = new JTextArea();
        areaHistorial.setEditable(false);

        JScrollPane scroll = new JScrollPane(areaHistorial);

        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);
        panelPrincipal.add(scroll, BorderLayout.CENTER);

        add(panelPrincipal);
        btnRegistrar.addActionListener(e -> registrarAccion());
        btnDeshacer.addActionListener(e -> deshacerAccion());
    }
    private void registrarAccion() {

        String descripcion = txtAccion.getText().trim();

        if (descripcion.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Debe escribir una acción."
            );

            return;
        }

        Accion accion = new Accion(descripcion);

        acciones.push(accion);

        actualizarHistorial();

        txtAccion.setText("");
    }
    private void actualizarHistorial() {

        areaHistorial.setText("");

        for (int i = acciones.size() - 1; i >= 0; i--) {

            areaHistorial.append(
                    acciones.get(i).toString() + "\n"
            );

        }
    }
    private void deshacerAccion() {

        if (acciones.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "No hay acciones para deshacer."
            );

            return;
        }

        Accion accionEliminada = acciones.pop();

        actualizarHistorial();

        JOptionPane.showMessageDialog(
                this,
                "Se deshizo la acción:\n" +
                        accionEliminada.getDescripcion()
        );
    }
}
package acceso;

import javax.swing.*;
import java.awt.*;
import java.util.HashSet;

public class VentanaAcceso extends JFrame {

    // Componentes gráficos
    private JTextField txtNombre;
    private JTextArea areaParticipantes;

    private JButton btnRegistrar;

    // Estructura HashSet
    private HashSet<Participante> participantes;

    public VentanaAcceso() {

        participantes = new HashSet<>();

        setTitle("Control de Acceso (HashSet)");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        iniciarComponentes();
    }

    private void iniciarComponentes() {

        JPanel panelPrincipal = new JPanel(new BorderLayout());

        JPanel panelSuperior = new JPanel();

        JLabel lblNombre = new JLabel("Nombre:");

        txtNombre = new JTextField(20);

        btnRegistrar = new JButton("Registrar Participante");

        panelSuperior.add(lblNombre);
        panelSuperior.add(txtNombre);
        panelSuperior.add(btnRegistrar);

        areaParticipantes = new JTextArea();
        areaParticipantes.setEditable(false);

        JScrollPane scroll = new JScrollPane(areaParticipantes);

        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);
        panelPrincipal.add(scroll, BorderLayout.CENTER);

        add(panelPrincipal);
        btnRegistrar.addActionListener(e -> registrarParticipante());
    }
    private void registrarParticipante() {

        String nombre = txtNombre.getText().trim();

        if (nombre.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Ingrese el nombre del participante."
            );

            return;
        }

        Participante participante = new Participante(nombre);

        boolean agregado = participantes.add(participante);

        if (agregado) {

            JOptionPane.showMessageDialog(
                    this,
                    "Participante registrado correctamente."
            );

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "El participante ya está registrado."
            );

        }

        actualizarParticipantes();

        txtNombre.setText("");
    }
    private void actualizarParticipantes() {

        areaParticipantes.setText("");

        for (Participante participante : participantes) {

            areaParticipantes.append(
                    participante.toString() + "\n"
            );

        }

    }
}
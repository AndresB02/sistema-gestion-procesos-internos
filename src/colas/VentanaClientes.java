package colas;

import javax.swing.*;
import java.awt.*;
import java.util.LinkedList;
import java.util.Queue;

public class VentanaClientes extends JFrame {

    // Componentes gráficos
    private JTextField txtNombre;
    private JTextArea areaClientes;

    private JButton btnRegistrar;
    private JButton btnAtender;

    // Cola de clientes
    private Queue<Cliente> colaClientes;

    // Contador de turnos
    private int turno = 1;

    public VentanaClientes() {

        colaClientes = new LinkedList<>();

        setTitle("Atención de Clientes (Colas)");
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

        btnRegistrar = new JButton("Registrar Cliente");
        btnAtender = new JButton("Atender Cliente");

        panelSuperior.add(lblNombre);
        panelSuperior.add(txtNombre);
        panelSuperior.add(btnRegistrar);
        panelSuperior.add(btnAtender);

        areaClientes = new JTextArea();
        areaClientes.setEditable(false);

        JScrollPane scroll = new JScrollPane(areaClientes);

        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);
        panelPrincipal.add(scroll, BorderLayout.CENTER);

        add(panelPrincipal);
        btnRegistrar.addActionListener(e -> registrarCliente());
        btnAtender.addActionListener(e -> atenderCliente());
    }
    private void registrarCliente() {

        String nombre = txtNombre.getText().trim();

        if (nombre.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Ingrese el nombre del cliente."
            );

            return;
        }

        Cliente cliente = new Cliente(turno, nombre);

        colaClientes.offer(cliente);

        turno++;

        actualizarCola();

        txtNombre.setText("");
    }
    private void actualizarCola() {

        areaClientes.setText("");

        for (Cliente cliente : colaClientes) {

            areaClientes.append(cliente.toString() + "\n");

        }

    }
    private void atenderCliente() {

        if (colaClientes.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "No hay clientes en espera."
            );

            return;
        }

        Cliente clienteAtendido = colaClientes.poll();

        actualizarCola();

        JOptionPane.showMessageDialog(
                this,
                "Cliente atendido:\n\n" +
                        clienteAtendido
        );
    }
}
package gui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import businessLogic.BLFacade;

public class CerrarVotacion extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JPanel panelNuevoPapa;
    private JButton btnCerrarVotacion;
    private JLabel lblResultado;

    public CerrarVotacion() {
        setTitle("Escrutinio Final");
        setSize(450, 350); 
        setLocationRelativeTo(null);
        
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(15, 20, 15, 20));
        contentPane.setLayout(new BoxLayout(contentPane, BoxLayout.Y_AXIS));
        setContentPane(contentPane);
        
        JLabel lblInfo = new JLabel("¿Proceder al recuento y cerrar la ronda actual?");
        lblInfo.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblInfo.setAlignmentX(Component.CENTER_ALIGNMENT);
        contentPane.add(lblInfo);
        
        contentPane.add(Box.createRigidArea(new Dimension(0, 10)));
        
        lblResultado = new JLabel(" ");
        lblResultado.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblResultado.setAlignmentX(Component.CENTER_ALIGNMENT);
        contentPane.add(lblResultado);
        
        contentPane.add(Box.createRigidArea(new Dimension(0, 10)));
        
        btnCerrarVotacion = new JButton("Realizar Recuento");
        btnCerrarVotacion.setFocusPainted(false);
        btnCerrarVotacion.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnCerrarVotacion.addActionListener(e -> realizarRecuento());
        contentPane.add(btnCerrarVotacion);
        
        contentPane.add(Box.createRigidArea(new Dimension(0, 20)));
        
        panelNuevoPapa = new JPanel();
        panelNuevoPapa.setLayout(new GridLayout(3, 2, 10, 10));
        panelNuevoPapa.setBorder(BorderFactory.createTitledBorder(null, "Registro del Nuevo Pontífice", 
                TitledBorder.CENTER, TitledBorder.TOP, new Font("Segoe UI", Font.BOLD, 12), Color.BLUE));
        
        panelNuevoPapa.add(new JLabel("Nombre papa (Ej: Francisco):"));
        JTextField txtNombrePapa = new JTextField();
        panelNuevoPapa.add(txtNombrePapa);
        
        panelNuevoPapa.add(new JLabel("Número (Ej: 1, 5):"));
        JTextField txtNumeroPapa = new JTextField();
        panelNuevoPapa.add(txtNumeroPapa);
        
        JButton btnAceptar = new JButton("Acepta el cargo");
        btnAceptar.setFocusPainted(false);
        btnAceptar.setBackground(new Color(200, 255, 200));
        btnAceptar.addActionListener(e -> {
            String nombre = txtNombrePapa.getText().trim();
            String numero = txtNumeroPapa.getText().trim();
            if(nombre.isEmpty() || numero.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Debe rellenar el nombre y el número del Papa.", "Aviso", JOptionPane.WARNING_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "¡Habemus Papam!\nLarga vida al Papa " + nombre + " " + numero, "Cónclave Finalizado", JOptionPane.INFORMATION_MESSAGE);
                dispose(); 
            }
        });
        
        JButton btnRechazar = new JButton("No acepta");
        btnRechazar.setFocusPainted(false);
        btnRechazar.setBackground(new Color(255, 200, 200));
        btnRechazar.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "El candidato ha rechazado el cargo.\nSe requiere iniciar una nueva votación.", "Cargo Rechazado", JOptionPane.WARNING_MESSAGE);
            dispose(); 
        });
        
        panelNuevoPapa.add(btnRechazar);
        panelNuevoPapa.add(btnAceptar);
        
        panelNuevoPapa.setVisible(false);
        contentPane.add(panelNuevoPapa);
        
        JButton btnSalir = new JButton("Cerrar Ventana");
        btnSalir.setFocusPainted(false);
        btnSalir.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnSalir.addActionListener(e -> dispose());
        contentPane.add(Box.createRigidArea(new Dimension(0, 10)));
        contentPane.add(btnSalir);
    }

    private void realizarRecuento() {
        BLFacade facade = MainGUI.getBusinessLogic();
        String resultado = facade.procesarCierreVotacion();
        
        btnCerrarVotacion.setEnabled(false);
        
        if (resultado.equals("Fumata blanca")) {
            lblResultado.setForeground(new Color(0, 150, 0)); 
            lblResultado.setText("¡FUMATA BLANCA! Mayoría alcanzada.");
            panelNuevoPapa.setVisible(true);
            this.revalidate(); 
            this.repaint();
        } else {
            lblResultado.setForeground(Color.RED);
            lblResultado.setText("FUMATA NEGRA. No hay mayoría.");
            JOptionPane.showMessageDialog(this, "No se han alcanzado los 2/3 de los votos.\nLa ronda se ha cerrado. Debe abrir una nueva votación.", "Fumata Negra", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
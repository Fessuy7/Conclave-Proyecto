package gui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.Date;
import businessLogic.BLFacade;
import domain.Votacion;

public class IniciarVotacion extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JLabel lblMensajeAzul;

    public IniciarVotacion() {
        setTitle("Control de Votaciones");
        setSize(480, 180);
        setLocationRelativeTo(null);
        
        contentPane = new JPanel();
        contentPane.setLayout(new BoxLayout(contentPane, BoxLayout.Y_AXIS));
        contentPane.setBorder(new EmptyBorder(20, 20, 20, 20));
        setContentPane(contentPane);
        
        JLabel lblInstruccion = new JLabel("Pulsa el botón para abrir la siguiente ronda de votación.");
        lblInstruccion.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblInstruccion.setAlignmentX(Component.CENTER_ALIGNMENT);
        contentPane.add(lblInstruccion);
        
        contentPane.add(Box.createRigidArea(new Dimension(0, 15))); 
        
        lblMensajeAzul = new JLabel(" ");
        lblMensajeAzul.setForeground(Color.BLUE);
        lblMensajeAzul.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblMensajeAzul.setAlignmentX(Component.CENTER_ALIGNMENT);
        contentPane.add(lblMensajeAzul);
        
        contentPane.add(Box.createVerticalGlue());
        
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER));
        
        JButton btnIniciar = new JButton("Abrir Nueva Votación");
        btnIniciar.setFocusPainted(false);
        btnIniciar.setBackground(new Color(220, 235, 255));
        
        btnIniciar.addActionListener(e -> {
            BLFacade facade = MainGUI.getBusinessLogic();
            Votacion v = facade.abrirNuevaVotacion(new Date());
            
            if (v != null) {
                lblMensajeAzul.setForeground(new Color(0, 100, 200));
                lblMensajeAzul.setText("Ronda iniciada con éxito. ID de Votación: " + v.getNumeroVotacion());
                btnIniciar.setEnabled(false); 
            } else {
                lblMensajeAzul.setForeground(Color.RED);
                lblMensajeAzul.setText("Error al conectar con la base de datos.");
            }
        });
        
        JButton btnCerrar = new JButton("Cerrar Ventana");
        btnCerrar.setFocusPainted(false);
        btnCerrar.addActionListener(e -> dispose());
        
        panelBotones.add(btnIniciar);
        panelBotones.add(btnCerrar);
        contentPane.add(panelBotones);
    }
}
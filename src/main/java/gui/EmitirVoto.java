package gui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import businessLogic.BLFacade;

public class EmitirVoto extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField txtCandidato;
    private String nombreCardenal;

    public EmitirVoto(String nombreCardenal) {
        this.nombreCardenal = nombreCardenal;
        
        setTitle("Cabina de Votación");
        setSize(400, 250);
        setLocationRelativeTo(null);
        
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(20, 20, 20, 20));
        contentPane.setLayout(new BoxLayout(contentPane, BoxLayout.Y_AXIS));
        setContentPane(contentPane);
        
        JLabel lblInfo = new JLabel("Elector activo: " + nombreCardenal);
        lblInfo.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblInfo.setForeground(Color.DARK_GRAY);
        lblInfo.setAlignmentX(Component.CENTER_ALIGNMENT);
        contentPane.add(lblInfo);
        
        contentPane.add(Box.createRigidArea(new Dimension(0, 20)));
        
        JPanel panelCandidato = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelCandidato.add(new JLabel("Voto a favor de:"));
        txtCandidato = new JTextField(15);
        panelCandidato.add(txtCandidato);
        contentPane.add(panelCandidato);
        
        JLabel lblMensaje = new JLabel(" ");
        lblMensaje.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblMensaje.setAlignmentX(Component.CENTER_ALIGNMENT);
        contentPane.add(lblMensaje);
        
        contentPane.add(Box.createRigidArea(new Dimension(0, 10)));
        
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER));
        
        JButton btnVotar = new JButton("Emitir Voto");
        btnVotar.setFocusPainted(false);
        btnVotar.setBackground(new Color(200, 255, 200));
        
        btnVotar.addActionListener(e -> {
            String candidato = txtCandidato.getText().trim();
            if (candidato.isEmpty()) {
                lblMensaje.setForeground(Color.RED);
                lblMensaje.setText("Por favor, escriba el nombre del candidato.");
                return;
            }
            
            BLFacade facade = MainGUI.getBusinessLogic();
            boolean exito = facade.registrarVoto(candidato, this.nombreCardenal);
            
            if (exito) {
                lblMensaje.setForeground(Color.BLUE);
                lblMensaje.setText("Voto registrado correctamente.");
                btnVotar.setEnabled(false); 
                txtCandidato.setEditable(false);
            } else {
                lblMensaje.setForeground(Color.RED);
                lblMensaje.setText("Error: Ya has votado o no eres un Elector válido.");
            }
        });
        
        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.setFocusPainted(false);
        btnCerrar.addActionListener(e -> dispose());
        
        panelBotones.add(btnVotar);
        panelBotones.add(btnCerrar);
        contentPane.add(panelBotones);
    }
}
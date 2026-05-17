package gui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class Login extends JFrame {
    
    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private CardLayout cardLayout;

    public Login() {
        setTitle("Sistema del Cónclave Vaticano - Acceso");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        cardLayout = new CardLayout();
        contentPane = new JPanel(cardLayout);
        setContentPane(contentPane);

        JPanel panelInicio = new JPanel(new GridLayout(4, 1, 15, 15));
        panelInicio.setBorder(new EmptyBorder(30, 60, 30, 60));
        
        JLabel lblTitulo = new JLabel("CÓNCLAVE VATICANO", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        JLabel lblSub = new JLabel("Seleccione su perfil de acceso:", SwingConstants.CENTER);
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        JButton btnMaestro = new JButton("Acceso: Maestro de Ceremonias");
        btnMaestro.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnMaestro.setFocusPainted(false);
        btnMaestro.addActionListener(e -> cardLayout.show(contentPane, "LOGIN_MAESTRO"));

        JButton btnCardenal = new JButton("Acceso: Cardenal Elector");
        btnCardenal.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnCardenal.setFocusPainted(false);
        btnCardenal.addActionListener(e -> cardLayout.show(contentPane, "LOGIN_CARDENAL"));

        panelInicio.add(lblTitulo);
        panelInicio.add(lblSub);
        panelInicio.add(btnMaestro);
        panelInicio.add(btnCardenal);

        JPanel panelMaestro = new JPanel(new GridLayout(4, 1, 10, 10));
        panelMaestro.setBorder(new EmptyBorder(30, 60, 30, 60));
        
        JLabel lblMaestro = new JLabel("Credenciales Administrativas", SwingConstants.CENTER);
        lblMaestro.setFont(new Font("Segoe UI", Font.BOLD, 16));
        
        JPasswordField txtPass = new JPasswordField();
        txtPass.setHorizontalAlignment(SwingConstants.CENTER);
        
        JButton btnEntrarM = new JButton("Ingresar al Panel de Control");
        btnEntrarM.setFocusPainted(false);
        btnEntrarM.addActionListener(e -> {
            String pass = new String(txtPass.getPassword());
            if(pass.equals("vaticano123")) { 
                MainGUI m = new MainGUI("Maestro", "Maestro de Ceremonias");
                m.setLocationRelativeTo(this);
                m.setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Clave incorrecta (Usa: vaticano123)", "Acceso Denegado", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        JButton btnVolver1 = new JButton("Volver");
        btnVolver1.setFocusPainted(false);
        btnVolver1.addActionListener(e -> cardLayout.show(contentPane, "INICIO"));
        
        panelMaestro.add(lblMaestro);
        panelMaestro.add(txtPass);
        panelMaestro.add(btnEntrarM);
        panelMaestro.add(btnVolver1);

        JPanel panelCardenal = new JPanel(new GridLayout(4, 1, 10, 10));
        panelCardenal.setBorder(new EmptyBorder(30, 60, 30, 60));
        
        JLabel lblCardenal = new JLabel("Identificación del Elector", SwingConstants.CENTER);
        lblCardenal.setFont(new Font("Segoe UI", Font.BOLD, 16));
        
        JTextField txtNombre = new JTextField();
        txtNombre.setHorizontalAlignment(SwingConstants.CENTER);
        
        JButton btnEntrarC = new JButton("Acceder a la Cabina de Votación");
        btnEntrarC.setFocusPainted(false);
        btnEntrarC.addActionListener(e -> {
            String nombre = txtNombre.getText().trim();
            if(!nombre.isEmpty()) {
                MainGUI m = new MainGUI("Cardenal", nombre);
                m.setLocationRelativeTo(this);
                m.setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Debe introducir su nombre para registrar el voto.", "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        });
        
        JButton btnVolver2 = new JButton("Volver");
        btnVolver2.setFocusPainted(false);
        btnVolver2.addActionListener(e -> cardLayout.show(contentPane, "INICIO"));

        panelCardenal.add(lblCardenal);
        panelCardenal.add(txtNombre);
        panelCardenal.add(btnEntrarC);
        panelCardenal.add(btnVolver2);

        contentPane.add(panelInicio, "INICIO");
        contentPane.add(panelMaestro, "LOGIN_MAESTRO");
        contentPane.add(panelCardenal, "LOGIN_CARDENAL");
        
        cardLayout.show(contentPane, "INICIO");
    }
}
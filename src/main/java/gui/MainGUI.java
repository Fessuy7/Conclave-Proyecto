package gui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import businessLogic.BLFacade;

public class MainGUI extends JFrame {
	
    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private static BLFacade appFacadeInterface;
    private String rol;
    private String nombreUsuario; 
	
    public static BLFacade getBusinessLogic() { return appFacadeInterface; }
    public static void setBussinessLogic(BLFacade facade) { appFacadeInterface = facade; }
	
    public MainGUI(String rol, String nombreUsuario) {
        this.rol = rol;
        this.nombreUsuario = nombreUsuario;
        
        setTitle("Dashboard - " + (rol.equals("Maestro") ? "Administración" : "Cabina de Votación"));
        setSize(450, rol.equals("Maestro") ? 450 : 250);
        setLocationRelativeTo(null); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
        contentPane = new JPanel(new BorderLayout(10, 10));
        contentPane.setBorder(new EmptyBorder(20, 30, 20, 30)); 
        
        JPanel panelNorte = new JPanel(new GridLayout(2, 1));
        JLabel lblTitulo = new JLabel(rol.equals("Maestro") ? "Gestión del Cónclave" : "Cabina Segura", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        JLabel lblUser = new JLabel("Usuario activo: " + nombreUsuario, SwingConstants.CENTER);
        lblUser.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        lblUser.setForeground(Color.GRAY);
        panelNorte.add(lblTitulo);
        panelNorte.add(lblUser);
        contentPane.add(panelNorte, BorderLayout.NORTH);

        JPanel panelCentral = new JPanel();
        panelCentral.setLayout(new GridLayout(rol.equals("Maestro") ? 4 : 1, 1, 15, 15));

        if (rol.equals("Maestro")) {
            JButton btnC1 = new JButton("1. Iniciar Cónclave y Validar Electores");
            btnC1.setFocusPainted(false); 
            btnC1.addActionListener(e -> {
                IniciarConclave ic = new IniciarConclave();
                ic.setLocationRelativeTo(this);
                ic.setVisible(true);
            });
            
            JButton btnC2 = new JButton("2. Abrir Nueva Ronda de Votación");
            btnC2.setFocusPainted(false);
            btnC2.addActionListener(e -> {
                IniciarVotacion iv = new IniciarVotacion();
                iv.setLocationRelativeTo(this);
                iv.setVisible(true);
            });
            
            JButton btnTest = new JButton("[TEST] Adelantar Tiempo (1 Hora)");
            btnTest.setFocusPainted(false);
            btnTest.setForeground(new Color(200, 50, 50));
            btnTest.addActionListener(e -> {
                getBusinessLogic().adelantarUnaHora();
                JOptionPane.showMessageDialog(this, "Reloj interno adelantado 1 hora.");
            });

            JButton btnC4 = new JButton("4. Escrutinio y Cierre de Votación");
            btnC4.setFocusPainted(false);
            btnC4.addActionListener(e -> {
                if (!getBusinessLogic().sePuedeCerrarVotacion()) {
                    JOptionPane.showMessageDialog(this, "Error: No ha transcurrido 1 hora desde el inicio de la votación.", "Operación Denegada", JOptionPane.ERROR_MESSAGE);
                } else {
                    CerrarVotacion cv = new CerrarVotacion();
                    cv.setLocationRelativeTo(this);
                    cv.setVisible(true);
                }
            });

            panelCentral.add(btnC1);
            panelCentral.add(btnC2);
            panelCentral.add(btnTest);
            panelCentral.add(btnC4);
        } else {
            JButton btnVotar = new JButton("3. Emitir Voto Secreto");
            btnVotar.setFocusPainted(false);
            btnVotar.setFont(new Font("Segoe UI", Font.BOLD, 14));
            btnVotar.setBackground(new Color(220, 240, 220));
            btnVotar.addActionListener(e -> {
                EmitirVoto ev = new EmitirVoto(nombreUsuario);
                ev.setLocationRelativeTo(this);
                ev.setVisible(true);
            });
            panelCentral.add(btnVotar);
        }
        contentPane.add(panelCentral, BorderLayout.CENTER);
        
        JButton btnSalir = new JButton("Cerrar Sesión");
        btnSalir.setFocusPainted(false);
        btnSalir.addActionListener(e -> {
            Login login = new Login();
            login.setLocationRelativeTo(this);
            login.setVisible(true);
            dispose();
        });
        contentPane.add(btnSalir, BorderLayout.SOUTH);
        
        setContentPane(contentPane);
    }
}
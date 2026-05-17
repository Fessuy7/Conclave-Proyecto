package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.Date;
import domain.Cardenal;
import domain.Conclave;
import businessLogic.BLFacade;

public class IniciarConclave extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTable tablaCardenales;
    private DefaultTableModel tableModel;
    private JLabel lblMensaje;

    public IniciarConclave() {
        setTitle("Iniciar Cónclave");
        setSize(550, 450); 
        setLocationRelativeTo(null);
        
        contentPane = new JPanel();
        contentPane.setLayout(new BorderLayout(10, 10));
        contentPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        setContentPane(contentPane);
        
        JLabel lblInfo = new JLabel("Marca los cardenales presentes en la Capilla Sixtina", SwingConstants.LEFT);
        lblInfo.setFont(new Font("Tahoma", Font.BOLD, 12));
        contentPane.add(lblInfo, BorderLayout.NORTH);
        
        String[] columnas = {"Nombre", "Cargo", "Presente"};
        tableModel = new DefaultTableModel(columnas, 0) {
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 2) return Boolean.class; 
                return String.class;
            }
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 2; 
            }
        };
        
        tablaCardenales = new JTable(tableModel);
        tablaCardenales.setRowHeight(25);
        tablaCardenales.getTableHeader().setFont(new Font("Tahoma", Font.BOLD, 12));
        JScrollPane scrollPane = new JScrollPane(tablaCardenales);
        contentPane.add(scrollPane, BorderLayout.CENTER);
        
        cargarCardenales();
        
        JPanel panelSur = new JPanel(new BorderLayout());
        
        lblMensaje = new JLabel(" ");
        lblMensaje.setForeground(Color.BLUE);
        lblMensaje.setFont(new Font("Tahoma", Font.BOLD, 12));
        panelSur.add(lblMensaje, BorderLayout.NORTH);
        
        JPanel panelBotones = new JPanel();
        JButton btnIniciar = new JButton("Iniciar Cónclave");
        btnIniciar.setFocusPainted(false);
        JButton btnCancelar = new JButton("Cerrar");
        btnCancelar.setFocusPainted(false);
        
        btnIniciar.addActionListener(e -> {
            BLFacade facade = MainGUI.getBusinessLogic();
            Conclave c = facade.crearConclave(new Date());
            
            if (c != null) {
                lblMensaje.setText("Cónclave iniciado correctamente");
                btnIniciar.setEnabled(false);
            } else {
                lblMensaje.setForeground(Color.RED);
                lblMensaje.setText("Error al iniciar el Cónclave.");
            }
        });
        
        btnCancelar.addActionListener(e -> dispose());
        
        panelBotones.add(btnIniciar);
        panelBotones.add(btnCancelar);
        panelSur.add(panelBotones, BorderLayout.SOUTH);
        
        contentPane.add(panelSur, BorderLayout.SOUTH);
    }
    
    private void cargarCardenales() {
        BLFacade facade = MainGUI.getBusinessLogic();
        List<Cardenal> lista = facade.getCardenales();
        for (Cardenal c : lista) {
            Object[] fila = { c.getNombre(), c.getCargo(), false };
            tableModel.addRow(fila);
        }
    }
}
package casino;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class PantallaInicio extends JFrame {

    public PantallaInicio() {
        setTitle("Lucky Java Casino - Elite Edition");
        setSize(500, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(7, 35, 7));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        panel.setLayout(null);

        JLabel titulo = new JLabel("LUCKY JAVA CASINO");
        titulo.setBounds(72, 104, 342, 42);
        titulo.setFont(new Font("Serif", Font.BOLD, 32));
        titulo.setForeground(new Color(212, 175, 55));
        panel.add(titulo);

        JLabel sub = new JLabel("INGRESE SU NOMBRE:");
        sub.setBounds(175, 186, 136, 15);
        sub.setFont(new Font("Tahoma", Font.BOLD, 12));
        sub.setForeground(Color.WHITE);
        panel.add(sub);

      
        JTextField campoNombre = new JTextField(15);
        campoNombre.setBounds(134, 211, 216, 39);
        campoNombre.setFont(new Font("Monospaced", Font.BOLD, 18));
        campoNombre.setHorizontalAlignment(JTextField.CENTER);
        campoNombre.setBackground(new Color(20, 50, 20));
        campoNombre.setForeground(Color.WHITE);
        campoNombre.setBorder(BorderFactory.createLineBorder(new Color(212, 175, 55), 2));
        panel.add(campoNombre);

        
        JButton btnEntrar = new JButton("ACCEDER A LA SALA");
        btnEntrar.setBounds(170, 290, 145, 19);
        btnEntrar.setFont(new Font("Tahoma", Font.BOLD, 14));
        btnEntrar.setBackground(new Color(212, 175, 55));
        btnEntrar.setForeground(Color.BLACK);
        btnEntrar.setFocusPainted(false);
        btnEntrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnEntrar.setBorder(BorderFactory.createLineBorder(Color.YELLOW, 1));
        panel.add(btnEntrar);

       
        btnEntrar.addActionListener(e -> {
            String nombre = campoNombre.getText().trim();
            if (nombre.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Debe ingresar un nombre.");
            } else {
                
                Jugador jugador = new Jugador(nombre, 500); 
                new MenuPrincipal(jugador).setVisible(true);
                this.dispose();
            }
        });

        getContentPane().add(panel);
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {}

        SwingUtilities.invokeLater(() -> {
            new PantallaInicio().setVisible(true);
        });
    }
}
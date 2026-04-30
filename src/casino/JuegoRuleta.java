package casino;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.Random;
import java.net.URL;

public class JuegoRuleta extends JFrame {

    private JPanel contentPane;
    private JTextField campoApuesta;
    private JTextField campoNumero;
    private JLabel lblMonedas;
    private JLabel lblResultado;
    private JLabel lblImagen; 
    private Jugador jugador;
    private MenuPrincipal menu;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                Jugador jugadorPrueba = new Jugador("Yhor Antony", 1000); 
                JuegoRuleta frame = new JuegoRuleta(jugadorPrueba, null);
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public JuegoRuleta(Jugador jugador, MenuPrincipal menu) {
        this.jugador = jugador;
        this.menu = menu;
        initialize();
    }

    private void initialize() {
        setTitle("🎡 Ruleta Casino - Lucky Java");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(480, 720); 
        setLocationRelativeTo(null);
        setResizable(false);

        contentPane = new JPanel();
        contentPane.setBackground(new Color(7, 40, 7));
        contentPane.setBorder(new EmptyBorder(20, 20, 20, 20));
        setContentPane(contentPane);
        contentPane.setLayout(null);

      
        JLabel lblTitulo = new JLabel("RULETA LUCKY JAVA");
        lblTitulo.setBounds(40, 30, 400, 40);
        lblTitulo.setForeground(new Color(212, 175, 55));
        lblTitulo.setFont(new Font("Serif", Font.BOLD, 26));
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        contentPane.add(lblTitulo);

       
        JLabel lblApuesta = new JLabel("💰 Tu Apuesta:");
        lblApuesta.setBounds(80, 100, 120, 25);
        lblApuesta.setForeground(Color.WHITE);
        lblApuesta.setFont(new Font("Tahoma", Font.BOLD, 14));
        contentPane.add(lblApuesta);

        campoApuesta = new JTextField("10");
        campoApuesta.setBounds(210, 100, 150, 25);
        contentPane.add(campoApuesta);

       
        JLabel lblElegir = new JLabel("🎯 Apostar a:");
        lblElegir.setBounds(80, 140, 120, 25);
        lblElegir.setForeground(Color.WHITE);
        lblElegir.setFont(new Font("Tahoma", Font.BOLD, 14));
        contentPane.add(lblElegir);

        String[] opciones = {"🔴 Rojo (x2)", "⚫ Negro (x2)", "🟢 Número (x10)"};
        JComboBox<String> comboOpciones = new JComboBox<>(opciones);
        comboOpciones.setBounds(210, 140, 150, 25);
        contentPane.add(comboOpciones);

        JLabel lblNum = new JLabel("N° (0-36):");
        lblNum.setBounds(80, 180, 120, 25);
        lblNum.setVisible(false);
        lblNum.setForeground(new Color(255, 215, 0));
        contentPane.add(lblNum);

        campoNumero = new JTextField("");
        campoNumero.setBounds(210, 180, 150, 25);
        campoNumero.setVisible(false);
        contentPane.add(campoNumero);

        
        JButton btnGirar = new JButton("¡GIRAR RULETA!");
        btnGirar.setBounds(80, 230, 300, 45);
        btnGirar.setBackground(new Color(212, 175, 55));
        btnGirar.setFont(new Font("Tahoma", Font.BOLD, 16));
        contentPane.add(btnGirar);

        
        lblResultado = new JLabel(" ");
        lblResultado.setBounds(40, 290, 400, 30);
        lblResultado.setHorizontalAlignment(SwingConstants.CENTER);
        lblResultado.setForeground(Color.CYAN);
        lblResultado.setFont(new Font("Tahoma", Font.BOLD, 16));
        contentPane.add(lblResultado);

        
        lblMonedas = new JLabel("Saldo Actual: " + jugador.getMonedas());
        lblMonedas.setBounds(40, 330, 400, 25);
        lblMonedas.setForeground(new Color(255, 215, 0));
        lblMonedas.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblMonedas.setHorizontalAlignment(SwingConstants.CENTER);
        contentPane.add(lblMonedas);

      
        JButton btnVolver = new JButton("🔙 Volver al Menú");
        btnVolver.setBounds(165, 370, 150, 35);
        btnVolver.setBackground(new Color(180, 0, 0));
        btnVolver.setForeground(Color.BLACK);
        contentPane.add(btnVolver);
        
      
        lblImagen = new JLabel(""); 
        lblImagen.setIcon(new ImageIcon(JuegoRuleta.class.getResource("/casino/images/Sin título.png")));
        lblImagen.setBounds(137, 454, 243, 219);
        contentPane.add(lblImagen);
        
        
    
        URL imgUrl = JuegoRuleta.class.getResource("/ruleta_perfecta.png");
        
        if (imgUrl != null) {
            lblImagen.setIcon(new ImageIcon(imgUrl));
        } else {
            System.err.println("Error: No se encontró la imagen en /casino/images/ruleta_perfecta.png");
            lblImagen.setText("⚠️ [Imagen no encontrada]");
            lblImagen.setForeground(Color.RED);
            lblImagen.setFont(new Font("Tahoma", Font.BOLD, 12));
        }

        // --- EVENTOS ---
        comboOpciones.addActionListener(e -> {
            boolean esNumero = comboOpciones.getSelectedIndex() == 2;
            lblNum.setVisible(esNumero);
            campoNumero.setVisible(esNumero);
        });

        btnGirar.addActionListener(e -> {
            try {
                int apuestaVal = Integer.parseInt(campoApuesta.getText().trim());
                if (!jugador.tieneSuficiente(apuestaVal)) {
                    lblResultado.setText("⚠️ Saldo insuficiente");
                    return;
                }
                
                Random rand = new Random();
                int numSorteado = rand.nextInt(37);
                boolean gano = false;
                int index = comboOpciones.getSelectedIndex();
                
                if (index == 0) { // Rojo
                    gano = (numSorteado != 0 && numSorteado % 2 != 0);
                } else if (index == 1) { // Negro
                    gano = (numSorteado != 0 && numSorteado % 2 == 0);
                } else { // Número exacto
                    gano = (numSorteado == Integer.parseInt(campoNumero.getText().trim()));
                }

                if (gano) {
                    jugador.ganar(apuestaVal);
                    lblResultado.setForeground(Color.GREEN);
                    lblResultado.setText("🎉 Ganaste con el " + numSorteado);
                } else {
                    jugador.perder(apuestaVal);
                    lblResultado.setForeground(Color.RED);
                    lblResultado.setText("😢 Salió el " + numSorteado);
                }
                lblMonedas.setText("Saldo Actual: " + jugador.getMonedas());
            } catch (Exception ex) {
                lblResultado.setText("⚠️ Revisa tu apuesta");
            }
        });

        btnVolver.addActionListener(e -> {
            if (menu != null) {
                menu.actualizarMonedas();
                menu.setVisible(true);
            }
            dispose();
        });
    }
}
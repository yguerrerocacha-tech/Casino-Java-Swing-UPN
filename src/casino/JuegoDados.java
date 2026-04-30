package casino;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.Random;

public class JuegoDados extends JFrame {

    private JPanel contentPane;
    private JLabel lblResultado, lblMonedas, lblRacha, lblDados;
    private JButton btnLanzar;
    private JTextField campoApuesta;
    
    private int apuesta, rachaConsecutiva = 0;
    private double multiplicadorRacha = 1.0;
    private Jugador jugador;
    private MenuPrincipal menu;
    private JLabel lblNewLabel;

   
    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                JuegoDados frame = new JuegoDados(new Jugador("Yhor Antony", 1000), null);
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public JuegoDados(Jugador jugador, MenuPrincipal menu) {
        this.jugador = jugador;
        this.menu = menu;
        initialize();
    }

    private void initialize() {
        setTitle("🎲 Dados - Lucky Streak Edition");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(480, 550);
        setLocationRelativeTo(null);
        setResizable(false);

        contentPane = new JPanel();
        contentPane.setBackground(new Color(7, 40, 7));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JLabel titulo = new JLabel("DADOS: LUCKY STREAK");
        titulo.setBounds(0, 30, 480, 40);
        titulo.setForeground(new Color(212, 175, 55));
        titulo.setFont(new Font("Serif", Font.BOLD, 26));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        contentPane.add(titulo);

        
        JLabel lblApuestaTexto = new JLabel("💰 Tu Apuesta:");
        lblApuestaTexto.setBounds(80, 100, 120, 25);
        lblApuestaTexto.setForeground(Color.WHITE);
        contentPane.add(lblApuestaTexto);

        campoApuesta = new JTextField("20");
        campoApuesta.setBounds(210, 100, 150, 25);
        contentPane.add(campoApuesta);

        
        String[] opciones = {"ALTA (8-12)", "BAJA (2-6)"};
        JComboBox<String> comboOpciones = new JComboBox<>(opciones);
        comboOpciones.setBounds(115, 140, 250, 30);
        contentPane.add(comboOpciones);

        btnLanzar = new JButton("🎲 LANZAR DADOS");
        btnLanzar.setBounds(115, 190, 250, 40);
        btnLanzar.setBackground(new Color(212, 175, 55));
        btnLanzar.setFont(new Font("Tahoma", Font.BOLD, 14));
        contentPane.add(btnLanzar);

      
        lblDados = new JLabel("🎲 - 🎲");
        lblDados.setBounds(0, 250, 480, 40);
        lblDados.setFont(new Font("Tahoma", Font.BOLD, 30));
        lblDados.setForeground(Color.WHITE);
        lblDados.setHorizontalAlignment(SwingConstants.CENTER);
        contentPane.add(lblDados);

        lblResultado = new JLabel(" ");
        lblResultado.setBounds(0, 300, 480, 30);
        lblResultado.setFont(new Font("Tahoma", Font.BOLD, 16));
        lblResultado.setHorizontalAlignment(SwingConstants.CENTER);
        contentPane.add(lblResultado);

        
        lblRacha = new JLabel("🔥 Racha actual: 0 | Multiplicador: x1.0");
        lblRacha.setBounds(0, 340, 480, 25);
        lblRacha.setForeground(Color.ORANGE);
        lblRacha.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblRacha.setHorizontalAlignment(SwingConstants.CENTER);
        contentPane.add(lblRacha);

        lblMonedas = new JLabel("Saldo: $" + jugador.getMonedas());
        lblMonedas.setBounds(0, 380, 480, 25);
        lblMonedas.setForeground(new Color(255, 215, 0));
        lblMonedas.setFont(new Font("Tahoma", Font.BOLD, 16));
        lblMonedas.setHorizontalAlignment(SwingConstants.CENTER);
        contentPane.add(lblMonedas);

        JButton btnVolver = new JButton("Volver");
        btnVolver.setBounds(190, 430, 100, 30);
        btnVolver.setBackground(Color.DARK_GRAY);
        btnVolver.setForeground(Color.BLACK);
        contentPane.add(btnVolver);
        
        lblNewLabel = new JLabel("");
        lblNewLabel.setIcon(new ImageIcon(JuegoDados.class.getResource("/casino/images/da1.png")));
        lblNewLabel.setBounds(24, 164, 396, 296);
        contentPane.add(lblNewLabel);

        
        btnLanzar.addActionListener(e -> {
            try {
                apuesta = Integer.parseInt(campoApuesta.getText().trim());
                if (!jugador.tieneSuficiente(apuesta)) {
                    lblResultado.setText("⚠️ Saldo insuficiente");
                    return;
                }

                Random rand = new Random();
                int d1 = rand.nextInt(6) + 1;
                int d2 = rand.nextInt(6) + 1;
                int suma = d1 + d2;
                lblDados.setText(d1 + " - " + d2);

                boolean esAlta = (suma >= 8);
                boolean esBaja = (suma <= 6);
                boolean gano = (comboOpciones.getSelectedIndex() == 0 && esAlta) || 
                               (comboOpciones.getSelectedIndex() == 1 && esBaja);

                if (gano) {
                    rachaConsecutiva++;
                    multiplicadorRacha = 1.0 + (rachaConsecutiva * 0.2); // Sube 0.2 por victoria
                    int premio = (int)(apuesta * multiplicadorRacha);
                    jugador.ganar(premio);
                    lblResultado.setForeground(Color.GREEN);
                    lblResultado.setText("🎉 ¡Ganaste $" + premio + "!");
                } else {
                    jugador.perder(apuesta);
                    rachaConsecutiva = 0;
                    multiplicadorRacha = 1.0;
                    lblResultado.setForeground(Color.RED);
                    lblResultado.setText("😢 Perdiste. La suma fue " + suma);
                }

                lblRacha.setText("🔥 Racha actual: " + rachaConsecutiva + " | Multiplicador: x" + String.format("%.1f", multiplicadorRacha));
                lblMonedas.setText("Saldo: $" + jugador.getMonedas());
            } catch (Exception ex) {
                lblResultado.setText("⚠️ Error en datos");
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
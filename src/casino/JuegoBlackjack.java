package casino;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.Random;
import java.net.URL;

public class JuegoBlackjack extends JFrame {

    private JPanel contentPane;
    private JLabel lblJugador, lblDealer, lblResultado, lblMonedas;
    private JButton btnPedir, btnPlantar, btnIniciar;
    private JTextField campoApuesta;
    
    private int totalJugador, totalDealer, apuesta;
    private Random rand = new Random();
    private Jugador jugador;
    private MenuPrincipal menu;

    
    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                Jugador jugadorPrueba = new Jugador("Yhor Antony", 1000); 
                JuegoBlackjack frame = new JuegoBlackjack(jugadorPrueba, null);
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public JuegoBlackjack(Jugador jugador, MenuPrincipal menu) {
        this.jugador = jugador;
        this.menu = menu;
        initialize();
    }

    private void initialize() {
        setTitle("🃏 Blackjack Master - Lucky Java");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 500, 550);
        setLocationRelativeTo(null);
        setResizable(false);

        contentPane = new JPanel();
        contentPane.setBackground(new Color(7, 45, 7));
        contentPane.setBorder(new EmptyBorder(20, 20, 20, 20));
        setContentPane(contentPane);
        contentPane.setLayout(null); 

       
        JLabel titulo = new JLabel("BLACKJACK ELITE");
        titulo.setBounds(0, 30, 500, 37);
        titulo.setFont(new Font("Serif", Font.BOLD, 28));
        titulo.setForeground(new Color(212, 175, 55));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        contentPane.add(titulo);

      
        JLabel lblApuestaTexto = new JLabel("💰 Tu Apuesta:");
        lblApuestaTexto.setBounds(110, 100, 110, 25);
        lblApuestaTexto.setForeground(Color.WHITE);
        lblApuestaTexto.setFont(new Font("Segoe UI", Font.BOLD, 14));
        contentPane.add(lblApuestaTexto);

        campoApuesta = new JTextField();
        campoApuesta.setBounds(230, 100, 150, 25);
        campoApuesta.setText("20");
        campoApuesta.setBackground(new Color(20, 60, 20));
        campoApuesta.setForeground(Color.WHITE);
        campoApuesta.setCaretColor(Color.YELLOW);
        campoApuesta.setFont(new Font("Segoe UI", Font.BOLD, 14));
        contentPane.add(campoApuesta);

      
        btnIniciar = new JButton("🎮 REPARTIR CARTAS");
        btnIniciar.setBounds(110, 140, 270, 35);
        btnIniciar.setBackground(new Color(212, 175, 55));
        btnIniciar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnIniciar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        contentPane.add(btnIniciar);

      
        lblJugador = new JLabel("🧑 Tu mano: -");
        lblJugador.setBounds(0, 200, 500, 22);
        lblJugador.setForeground(Color.WHITE);
        lblJugador.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblJugador.setHorizontalAlignment(SwingConstants.CENTER);
        contentPane.add(lblJugador);

        lblDealer = new JLabel("🤖 Dealer: -");
        lblDealer.setBounds(0, 230, 500, 22);
        lblDealer.setForeground(new Color(200, 200, 200));
        lblDealer.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblDealer.setHorizontalAlignment(SwingConstants.CENTER);
        contentPane.add(lblDealer);

        
        btnPedir = new JButton("🃏 Pedir Carta");
        btnPedir.setBounds(110, 270, 130, 35);
        btnPedir.setEnabled(false);
        btnPedir.setBackground(new Color(0, 128, 0)); 
        btnPedir.setForeground(Color.BLACK); 
        btnPedir.setFont(new Font("Segoe UI", Font.BOLD, 13));
        contentPane.add(btnPedir);

        btnPlantar = new JButton("✋ Plantarse");
        btnPlantar.setBounds(250, 270, 130, 35);
        btnPlantar.setEnabled(false);
        btnPlantar.setBackground(new Color(178, 34, 34)); 
        btnPlantar.setForeground(Color.BLACK); 
        btnPlantar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        contentPane.add(btnPlantar);

       
        lblResultado = new JLabel(" ");
        lblResultado.setBounds(20, 330, 450, 30);
        lblResultado.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblResultado.setHorizontalAlignment(SwingConstants.CENTER);
        contentPane.add(lblResultado);

        lblMonedas = new JLabel("Saldo: $" + jugador.getMonedas());
        lblMonedas.setBounds(0, 370, 500, 25);
        lblMonedas.setForeground(new Color(255, 215, 0));
        lblMonedas.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblMonedas.setHorizontalAlignment(SwingConstants.CENTER);
        contentPane.add(lblMonedas);

        JButton btnVolver = new JButton("🔙 VOLVER AL MENÚ");
        btnVolver.setBounds(300, 416, 170, 35);
        btnVolver.setBackground(Color.DARK_GRAY);
        btnVolver.setForeground(Color.BLACK);
        contentPane.add(btnVolver);
        
       
        JLabel lblImagen = new JLabel("");
        lblImagen.setIcon(new ImageIcon(JuegoBlackjack.class.getResource("/casino/images/images.png")));
        lblImagen.setBounds(0, 368, 177, 135);
        URL imgUrl = getClass().getResource("/casino/images/images.png");
        if (imgUrl != null) {
            lblImagen.setIcon(new ImageIcon(imgUrl));
        } else {
            System.err.println("Imagen Blackjack no encontrada");
        }
        contentPane.add(lblImagen);

       

        btnIniciar.addActionListener(e -> {
            try {
                apuesta = Integer.parseInt(campoApuesta.getText().trim());
                if (!jugador.tieneSuficiente(apuesta)) {
                    lblResultado.setForeground(Color.ORANGE);
                    lblResultado.setText("⚠️ Saldo insuficiente");
                    return;
                }
                
             
                totalJugador = rand.nextInt(10) + 1 + rand.nextInt(10) + 1;
                totalDealer = rand.nextInt(10) + 1 + rand.nextInt(10) + 1;
                
                lblJugador.setText("🧑 Tu mano: " + totalJugador);
                lblDealer.setText("🤖 Dealer: [?]");
                lblResultado.setText("");
                
                
                if (totalJugador == 21) {
                    int premio = (int)(apuesta * 1.5);
                    jugador.ganar(premio);
                    lblResultado.setForeground(Color.CYAN);
                    lblResultado.setText("✨ BLACKJACK NATURAL! Ganaste $" + premio);
                    lblMonedas.setText("Saldo: $" + jugador.getMonedas());
                    btnIniciar.setEnabled(true);
                } else {
                    btnPedir.setEnabled(true);
                    btnPlantar.setEnabled(true);
                    btnIniciar.setEnabled(false);
                }
            } catch (NumberFormatException ex) {
                lblResultado.setForeground(Color.ORANGE);
                lblResultado.setText("⚠️ Error: Ingresa solo números");
            }
        });

        btnPedir.addActionListener(e -> {
            totalJugador += rand.nextInt(10) + 1;
            lblJugador.setText("🧑 Tu mano: " + totalJugador);
            if (totalJugador > 21) {
                jugador.perder(apuesta);
                lblResultado.setForeground(Color.RED);
                lblResultado.setText("💥 ¡Te pasaste de 21! Perdiste $" + apuesta);
                terminarRonda();
            } else if (totalJugador == 21) {
                btnPlantar.doClick(); 
            }
        });

        btnPlantar.addActionListener(e -> {
            lblDealer.setText("🤖 Dealer: " + totalDealer);
            while (totalDealer < 17) {
                totalDealer += rand.nextInt(10) + 1;
                lblDealer.setText("🤖 Dealer: " + totalDealer);
            }
            
            
            if (totalDealer > 21 || totalJugador > totalDealer) {
                jugador.ganar(apuesta);
                lblResultado.setForeground(Color.GREEN);
                lblResultado.setText("🎉 ¡Le ganaste al Dealer con " + totalJugador + "!");
            } else if (totalJugador == totalDealer) {
                lblResultado.setForeground(Color.LIGHT_GRAY);
                lblResultado.setText("🤝 Empate. Nadie pierde.");
            } else {
                jugador.perder(apuesta);
                lblResultado.setForeground(Color.RED);
                lblResultado.setText("😢 El Dealer gana con " + totalDealer);
            }
            terminarRonda();
        });

        btnVolver.addActionListener(e -> {
            if (menu != null) { 
                menu.actualizarMonedas();
                menu.setVisible(true);
            }
            dispose();
        });
    }

    private void terminarRonda() {
        lblMonedas.setText("Saldo: $" + jugador.getMonedas());
        btnPedir.setEnabled(false);
        btnPlantar.setEnabled(false);
        btnIniciar.setEnabled(true);
    }
}
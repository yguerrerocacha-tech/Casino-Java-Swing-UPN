package casino;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionListener;

public class MenuPrincipal extends JFrame {

	private JPanel contentPane;
	private JLabel lblMonedas;
	private Jugador jugador;

	
	public MenuPrincipal() {
		this(new Jugador("Usuario", 1000));
	}

	public MenuPrincipal(Jugador jugador) {
		this.jugador = jugador;
		initialize();
	}

	private void initialize() {
		setTitle("🎰 Lucky Java Casino - Menú");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setBounds(100, 100, 500, 550);
		setLocationRelativeTo(null);
		setResizable(false);

		contentPane = new JPanel();
		contentPane.setBackground(new Color(10, 40, 10));
		contentPane.setBorder(new EmptyBorder(20, 20, 20, 20));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		
		JLabel lblBienvenida = new JLabel("Bienvenido, " + jugador.getNombre() + "!");
		lblBienvenida.setBounds(132, 131, 400, 26);
		lblBienvenida.setFont(new Font("Arial", Font.BOLD, 22));
		lblBienvenida.setForeground(new Color(255, 215, 0));
		contentPane.add(lblBienvenida);

		
		lblMonedas = new JLabel("💰 Monedas: " + jugador.getMonedas());
		lblMonedas.setBounds(167, 177, 151, 22);
		lblMonedas.setFont(new Font("Arial", Font.BOLD, 18));
		lblMonedas.setForeground(Color.WHITE);
		contentPane.add(lblMonedas);

		
		JButton btnDados = new JButton("🎲 Jugar Dados");
		btnDados.setBounds(132, 229, 222, 27);
		btnDados.setFont(new Font("Arial", Font.BOLD, 16));
		btnDados.setBackground(new Color(255, 215, 0));
		btnDados.setFocusPainted(false);
		btnDados.setCursor(new Cursor(Cursor.HAND_CURSOR));
		contentPane.add(btnDados);

		
		JButton btnRuleta = new JButton("🎡 Jugar Ruleta");
		btnRuleta.setBounds(132, 271, 222, 27);
		btnRuleta.setFont(new Font("Arial", Font.BOLD, 16));
		btnRuleta.setBackground(new Color(255, 215, 0));
		btnRuleta.setFocusPainted(false);
		btnRuleta.setCursor(new Cursor(Cursor.HAND_CURSOR));
		contentPane.add(btnRuleta);

		
		JButton btnBlackjack = new JButton("🃏 Jugar Blackjack");
		btnBlackjack.setBounds(132, 313, 222, 27);
		btnBlackjack.setFont(new Font("Arial", Font.BOLD, 16));
		btnBlackjack.setBackground(new Color(255, 215, 0));
		btnBlackjack.setFocusPainted(false);
		btnBlackjack.setCursor(new Cursor(Cursor.HAND_CURSOR));
		contentPane.add(btnBlackjack);

		
		JButton btnSalir = new JButton("🚪 Salir del Casino");
		btnSalir.setBounds(132, 355, 222, 27);
		btnSalir.setFont(new Font("Arial", Font.BOLD, 16));
		btnSalir.setBackground(Color.BLACK);
		btnSalir.setForeground(Color.RED);
		btnSalir.setFocusPainted(false);
		btnSalir.setCursor(new Cursor(Cursor.HAND_CURSOR));
		contentPane.add(btnSalir);

		
		btnDados.addActionListener(e -> {
			new JuegoDados(jugador, this).setVisible(true);
			setVisible(false);
		});

		btnRuleta.addActionListener(e -> {
			new JuegoRuleta(jugador, this).setVisible(true);
			setVisible(false);
		});

		btnBlackjack.addActionListener(e -> {
			new JuegoBlackjack(jugador, this).setVisible(true);
			setVisible(false);
		});

		btnSalir.addActionListener(e -> {
			JOptionPane.showMessageDialog(this,
					"👋 ¡Hasta luego " + jugador.getNombre() + "!\n💰 Te vas con " + jugador.getMonedas() + " monedas.",
					"Adiós", JOptionPane.INFORMATION_MESSAGE);
			System.exit(0);
		});
	}

	public void actualizarMonedas() {
		lblMonedas.setText("💰 Monedas: " + jugador.getMonedas());
	}

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
				MenuPrincipal frame = new MenuPrincipal(new Jugador("Yhor Antony", 1000));
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}
}
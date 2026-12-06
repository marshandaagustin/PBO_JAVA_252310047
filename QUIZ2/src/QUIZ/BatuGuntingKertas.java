package QUIZ;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class BatuGuntingKertas extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel skorLabel;
	private JLabel pemainLabel;
	private JLabel komputerLabel;
	private JLabel hasilLabel;

	private String[] pilihan = { "Batu", "Gunting", "Kertas" };
	private int skorPemain = 0;
	private int skorKomputer = 0;
	private int skorSeri = 0;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					BatuGuntingKertas frame = new BatuGuntingKertas();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public BatuGuntingKertas() {
		setTitle("Game Batu Gunting Kertas");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 420, 270);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(128, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		skorLabel = new JLabel("Anda: 0   Komputer: 0   Seri: 0");
		skorLabel.setBounds(25, 20, 350, 20);
		contentPane.add(skorLabel);

		pemainLabel = new JLabel("Pilihan Anda: -");
		pemainLabel.setBounds(25, 60, 350, 20);
		contentPane.add(pemainLabel);

		komputerLabel = new JLabel("Pilihan Komputer: -");
		komputerLabel.setBounds(25, 90, 350, 20);
		contentPane.add(komputerLabel);

		hasilLabel = new JLabel("Hasil: Silakan pilih!");
		hasilLabel.setBounds(25, 130, 350, 20);
		contentPane.add(hasilLabel);

		JButton batuButton = new JButton("Batu");
		batuButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				mainkan(0);
			}
		});
		batuButton.setBounds(25, 175, 100, 30);
		contentPane.add(batuButton);

		JButton guntingButton = new JButton("Gunting");
		guntingButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				mainkan(1);
			}
		});
		guntingButton.setBounds(150, 175, 100, 30);
		contentPane.add(guntingButton);

		JButton kertasButton = new JButton("Kertas");
		kertasButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				mainkan(2);
			}
		});
		kertasButton.setBounds(275, 175, 100, 30);
		contentPane.add(kertasButton);
	}

	private void mainkan(int pemain) {
		int komputer = (int) (Math.random() * 3);

		pemainLabel.setText("Pilihan Anda: " + pilihan[pemain]);
		komputerLabel.setText("Pilihan Komputer: " + pilihan[komputer]);

		if (pemain == komputer) {
			skorSeri++;
			hasilLabel.setText("Hasil: Seri!");
		} else if ((pemain + 1) % 3 == komputer) {
			skorPemain++;
			hasilLabel.setText("Hasil: Anda menang!");
		} else {
			skorKomputer++;
			hasilLabel.setText("Hasil: Anda kalah!");
		}

		updateSkor();
	}

	private void updateSkor() {
		skorLabel.setText("Anda: " + skorPemain + "   Komputer: " + skorKomputer + "   Seri: " + skorSeri);
	}
}
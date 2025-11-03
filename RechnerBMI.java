package BMIRechner;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JRadioButton;

public class RechnerBMI extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtGroesse;
	private JTextField txtGewicht;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					RechnerBMI frame = new RechnerBMI();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public RechnerBMI() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 852, 451);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(153, 0, 0));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
// REQ-003: Label für Eingabe der Körpergröße
		JLabel lblGroesse = new JLabel("Größe (cm):");
		lblGroesse.setForeground(new Color(153, 204, 255));
		lblGroesse.setFont(new Font("Berlin Sans FB", Font.PLAIN, 20));
		lblGroesse.setBackground(new Color(153, 0, 51));
		lblGroesse.setBounds(50, 60, 150, 30);
		contentPane.add(lblGroesse);
		
		JLabel lblNewLabel = new JLabel("Bitte Größe in cm & Gewicht in kg eingeben!");
		lblNewLabel.setBounds(43, 11, 418, 26);
		lblNewLabel.setForeground(new Color(204, 255, 255));
		lblNewLabel.setFont(new Font("Berlin Sans FB", Font.PLAIN, 20));
		contentPane.add(lblNewLabel);
		
// REQ-003: Label für Eingabe des Körpergewichts
		JLabel lblGewicht = new JLabel("Gewicht (kg):");
		lblGewicht.setForeground(new Color(153, 204, 255));
		lblGewicht.setFont(new Font("Berlin Sans FB", Font.PLAIN, 20));
		lblGewicht.setBackground(new Color(153, 0, 0));
		lblGewicht.setBounds(50, 100, 150, 30);
		contentPane.add(lblGewicht);
		
// REQ-003: Textfeld für Eingabe der Körpergröße
		txtGroesse = new JTextField();
		txtGroesse.setFont(new Font("Berlin Sans FB", Font.PLAIN, 20));
		txtGroesse.setBackground(new Color(255, 204, 255));
		txtGroesse.setBounds(300, 60, 150, 30);
		contentPane.add(txtGroesse);
		txtGroesse.setColumns(10);
		
// REQ-003: Textfeld für Eingabe des Körpergewichts
		txtGewicht = new JTextField();
		txtGewicht.setFont(new Font("Berlin Sans FB", Font.PLAIN, 20));
		txtGewicht.setColumns(10);
		txtGewicht.setBackground(new Color(255, 204, 255));
		txtGewicht.setBounds(300, 100, 150, 30);
		contentPane.add(txtGewicht);
		
// REQ-003: Radiobutton für Geschlechtsauswahl 'männlich'
		JRadioButton rdbtnMann = new JRadioButton("männlich");
		rdbtnMann.setForeground(new Color(175, 238, 238));
		rdbtnMann.setFont(new Font("Berlin Sans FB", Font.PLAIN, 16));
		rdbtnMann.setBackground(new Color(153, 0, 0));
		rdbtnMann.setBounds(50, 150, 150, 30);
		contentPane.add(rdbtnMann);
		
// REQ-003: Radiobutton für Geschlechtsauswahl 'weiblich'
		JRadioButton rdbtnWeiblich = new JRadioButton("weiblich");
		rdbtnWeiblich.setForeground(new Color(175, 238, 238));
		rdbtnWeiblich.setFont(new Font("Berlin Sans FB", Font.PLAIN, 16));
		rdbtnWeiblich.setBackground(new Color(153, 0, 0));
		rdbtnWeiblich.setBounds(300, 150, 150, 30);
		contentPane.add(rdbtnWeiblich);
		
		ButtonGroup geschlechtGroup = new ButtonGroup();
		geschlechtGroup.add(rdbtnMann);
		geschlechtGroup.add(rdbtnWeiblich);
		
		
		
		
		JButton btnBeenden = new JButton("Beenden");
		btnBeenden.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		btnBeenden.setForeground(new Color(128, 0, 0));
		btnBeenden.setFont(new Font("Berlin Sans FB", Font.ITALIC, 20));
		btnBeenden.setBackground(new Color(153, 102, 255));
		btnBeenden.setBounds(300, 200, 150, 30);
		contentPane.add(btnBeenden);
		
// REQ-001: Label zur Anzeige des berechneten BMI-Werts
		JLabel lblBmi = new JLabel("BMI");
		lblBmi.setForeground(new Color(153, 204, 255));
		lblBmi.setFont(new Font("Berlin Sans FB", Font.PLAIN, 20));
		lblBmi.setBackground(new Color(153, 0, 51));
		lblBmi.setBounds(200, 250, 150, 30);
		contentPane.add(lblBmi);
		
// REQ-002: Label zur Anzeige der Bewertung basierend auf dem BMI
		JLabel lblBewertung = new JLabel("Bewertung"); 
		lblBewertung.setForeground(new Color(153, 204, 255));
		lblBewertung.setFont(new Font("Berlin Sans FB", Font.PLAIN, 20));
		lblBewertung.setBackground(new Color(153, 0, 0));
		lblBewertung.setBounds(200, 275, 626, 100); 
		contentPane.add(lblBewertung);
		
// REQ-004: Button zur Auslösung der BMI-Berechnung
		JButton btnRechnen = new JButton("Berechnen");
		btnRechnen.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String groesse = txtGroesse.getText();
				String gewicht = txtGewicht.getText();
				
				// Berechnung des BMI Mann oder Frau
				String geschlecht = "";
				if (rdbtnMann.isSelected()) {
					geschlecht = "männlich";
				} else if (rdbtnWeiblich.isSelected()) {
					geschlecht = "weiblich";
				} 
				switch (geschlecht) {
					case "männlich":
						try {
							double groesseDm = Double.parseDouble(groesse)/100;
							double gewichtD = Double.parseDouble(gewicht);
// REQ-001: Berechnung des BMI nach der Formel: Gewicht / (Größe in m)^2
							double BMID = gewichtD/(groesseDm*groesseDm);
							String BMI = String.format("%.2f", BMID);
							lblBmi.setText("BMI: "+BMI);
// REQ-002: Klassifikation des BMI-Werts gemäß WHO-Kategorien
							if (BMID<18.5) {
								lblBewertung.setText("Untergewicht – Bitte achten Sie auf eine ausgewogene Ernährung.");
// REQ-002: Klassifikation des BMI-Werts gemäß WHO-Kategorien
 							}else if (BMID>=18.5 && BMID<25) {
								lblBewertung.setText("Normalgewicht – Ihr BMI liegt im empfohlenen Bereich.");
 							} else if (BMID>=25 && BMID<30) {
								lblBewertung.setText("Übergewicht – Eine gesunde Lebensweise wird empfohlen.");
// REQ-002: Klassifikation des BMI-Werts gemäß WHO-Kategorien
							} else {
								lblBewertung.setText("Adipositas – Bitte ziehen Sie eine medizinische Beratung in Betracht.");
 							}
// REQ-005: Fehlerbehandlung bei ungültiger Eingabe (z. B. Buchstaben statt Zahlen)
						} catch (NumberFormatException ex) {
							lblBmi.setText("");
							lblBewertung.setText("Ungültige Eingabe – Bitte geben Sie Zahlen in korrektem Format ein.");
 						}
						break;
					case "weiblich":
try {
						double groesseDm = Double.parseDouble(groesse)/100;
						double gewichtD = Double.parseDouble(gewicht);
// REQ-001: Berechnung des BMI nach der Formel: Gewicht / (Größe in m)^2
						double BMID = gewichtD/(groesseDm*groesseDm);
						String BMI = String.format("%.2f", BMID);
						lblBmi.setText("BMI: "+BMI);
						try {
// REQ-002: Klassifikation des BMI-Werts gemäß WHO-Kategorien
						if (BMID<18.5) {
							lblBewertung.setText("Untergewicht – Bitte achten Sie auf eine ausgewogene Ernährung.");
// REQ-002: Klassifikation des BMI-Werts gemäß WHO-Kategorien
						}else if (BMID>=18.5 && BMID<=24) {
							lblBewertung.setText("Normalgewicht – Ihr BMI liegt im empfohlenen Bereich.");
 						} else if (BMID>24 && BMID<27) {
							lblBewertung.setText("Leichtes Übergewicht – Achten Sie auf Ihre Ernährung und Bewegung.");
// REQ-002: Klassifikation des BMI-Werts gemäß WHO-Kategorien
 						} else {
							lblBewertung.setText("Starkes Übergewicht – Eine ärztliche Beratung könnte hilfreich sein.");
// REQ-005: Fehlerbehandlung bei ungültiger Eingabe (z. B. Buchstaben statt Zahlen)
}} catch (NumberFormatException ex) {
    lblBmi.setText("");
    lblBewertung.setText("Ungültige Eingabe – Bitte geben Sie Zahlen in korrektem Format ein.");
    break;
}
						}
						
// REQ-005: Fehlerbehandlung bei ungültiger Eingabe (z. B. Buchstaben statt Zahlen)
						 catch (NumberFormatException ex) {
								lblBmi.setText("");
								lblBewertung.setText("Ungültige Eingabe – Bitte geben Sie Zahlen in korrektem Format ein.");
 								
					}
						break;
					default:
						
						lblBewertung.setText("Geschlecht nicht ausgewählt");
				}
			}
				
			
		});
		
		btnRechnen.setForeground(new Color(128, 0, 0));
		btnRechnen.setFont(new Font("Berlin Sans FB", Font.ITALIC, 20));
		btnRechnen.setBackground(new Color(153, 102, 255));
		btnRechnen.setBounds(50, 200, 150, 30);
		contentPane.add(btnRechnen);
		
		JLabel lblNewLabel_1 = new JLabel("by a zero!");
		lblNewLabel_1.setForeground(new Color(128, 0, 0));
		lblNewLabel_1.setFont(new Font("Berlin Sans FB", Font.PLAIN, 5));
		lblNewLabel_1.setBounds(30, 372, 97, 14);
		contentPane.add(lblNewLabel_1);
		
		

	}
}
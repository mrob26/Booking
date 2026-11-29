package vista;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;

public class VentanaInicio extends JFrame {

	 private JPanel contentPane;

	    public static void main(String[] args) {
	        EventQueue.invokeLater(new Runnable() {
	            public void run() {
	                try {
	                    new VentanaInicio().setVisible(true);
	                } catch (Exception e) {
	                    e.printStackTrace();
	                }
	            }
	        });
	    }

	    public VentanaInicio() {
	        setTitle("Booking de Artistas RD");
	        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        setBounds(100, 100, 450, 320);
	        setLocationRelativeTo(null);          

	        contentPane = new JPanel();
	        contentPane.setBackground(new Color(25, 25, 60));
	        contentPane.setLayout(null);
	        setContentPane(contentPane);

	        JLabel lblTitulo = new JLabel("BOOKING DE ARTISTAS RD");
	        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
	        lblTitulo.setForeground(Color.WHITE);
	        lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 22));
	        lblTitulo.setBounds(20, 40, 400, 40);
	        contentPane.add(lblTitulo);

	        JLabel lblSubtitulo = new JLabel("¿Cómo quieres entrar?");
	        lblSubtitulo.setHorizontalAlignment(SwingConstants.CENTER);
	        lblSubtitulo.setForeground(Color.LIGHT_GRAY);
	        lblSubtitulo.setFont(new Font("Tahoma", Font.PLAIN, 14));
	        lblSubtitulo.setBounds(20, 90, 400, 25);
	        contentPane.add(lblSubtitulo);

	        JButton btnArtista = new JButton("Soy Artista");
	        btnArtista.setFont(new Font("Tahoma", Font.BOLD, 14));
	        btnArtista.setBounds(40, 150, 160, 60);
	        btnArtista.addActionListener(new ActionListener() {
	            public void actionPerformed(ActionEvent e) {
	                new VentanaAcceso("ARTISTA").setVisible(true);   
	                dispose();                                       
	            }
	        });
	        contentPane.add(btnArtista);

	        JButton btnCliente = new JButton("Soy Cliente");
	        btnCliente.setFont(new Font("Tahoma", Font.BOLD, 14));
	        btnCliente.setBounds(240, 150, 160, 60);
	        btnCliente.addActionListener(new ActionListener() {
	            public void actionPerformed(ActionEvent e) {
	                new VentanaAcceso("CLIENTE").setVisible(true);
	                dispose();
	            }
	        });
	        contentPane.add(btnCliente);
	    }
	}
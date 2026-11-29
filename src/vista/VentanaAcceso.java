package vista;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTabbedPane;
import javax.swing.JTextField;

import datos.UsuarioDAO;
import modelo.Artista;
import modelo.Cliente;

public class VentanaAcceso extends JFrame{
	 private String tipo;                         
	    private UsuarioDAO dao = new UsuarioDAO();

	    private JPanel contentPane;
	    private JTextField txtCorreoLogin;
	    private JPasswordField txtClaveLogin;	    
	    private JTextField txtNombre;
	    private JTextField txtCorreo;
	    private JPasswordField txtClave;
	    private JTextField txtTelefono;	   
	    private JPanel panelArtista;
	    private JTextField txtNombreArtistico;
	    private JComboBox<String> cmbTipoArtista;
	    private JComboBox<String> cmbGenero;	    
	    private JPanel panelCliente;
	    private JComboBox<String> cmbTipoCliente;

	    private JButton btnRegistrar;

	    public VentanaAcceso(String tipo) {
	        this.tipo = tipo;
	        setTitle("ARTISTA".equals(tipo) ? "Acceso de artistas" : "Acceso de clientes");
	        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        setBounds(100, 100, 450, 540);
	        setLocationRelativeTo(null);

	        contentPane = new JPanel();
	        contentPane.setLayout(null);
	        setContentPane(contentPane);

	        JTabbedPane pestanas = new JTabbedPane(JTabbedPane.TOP);
	        pestanas.setBounds(10, 10, 414, 440);
	        contentPane.add(pestanas);

	        JPanel panelLogin = new JPanel();
	        panelLogin.setLayout(null);
	        pestanas.addTab("Iniciar sesión", null, panelLogin, null);

	        JLabel lblCorreoLogin = new JLabel("Correo:");
	        lblCorreoLogin.setBounds(20, 40, 110, 25);
	        panelLogin.add(lblCorreoLogin);

	        txtCorreoLogin = new JTextField();
	        txtCorreoLogin.setBounds(140, 40, 230, 25);
	        panelLogin.add(txtCorreoLogin);

	        JLabel lblClaveLogin = new JLabel("Contraseña:");
	        lblClaveLogin.setBounds(20, 80, 110, 25);
	        panelLogin.add(lblClaveLogin);

	        txtClaveLogin = new JPasswordField();
	        txtClaveLogin.setBounds(140, 80, 230, 25);
	        panelLogin.add(txtClaveLogin);

	        JButton btnEntrar = new JButton("Entrar");
	        btnEntrar.setFont(new Font("Tahoma", Font.BOLD, 13));
	        btnEntrar.setBounds(140, 130, 130, 35);
	        btnEntrar.addActionListener(new ActionListener() {
	            public void actionPerformed(ActionEvent e) {
	                iniciarSesion();
	            }
	        });
	        panelLogin.add(btnEntrar);

	        JPanel panelRegistro = new JPanel();
	        panelRegistro.setLayout(null);
	        pestanas.addTab("Registrarse", null, panelRegistro, null);

	        JLabel lblNombre = new JLabel("Nombre completo:");
	        lblNombre.setBounds(20, 15, 120, 25);
	        panelRegistro.add(lblNombre);
	        txtNombre = new JTextField();
	        txtNombre.setBounds(140, 15, 230, 25);
	        panelRegistro.add(txtNombre);

	        JLabel lblCorreo = new JLabel("Correo:");
	        lblCorreo.setBounds(20, 50, 120, 25);
	        panelRegistro.add(lblCorreo);
	        txtCorreo = new JTextField();
	        txtCorreo.setBounds(140, 50, 230, 25);
	        panelRegistro.add(txtCorreo);

	        JLabel lblClave = new JLabel("Contraseña:");
	        lblClave.setBounds(20, 85, 120, 25);
	        panelRegistro.add(lblClave);
	        txtClave = new JPasswordField();
	        txtClave.setBounds(140, 85, 230, 25);
	        panelRegistro.add(txtClave);

	        JLabel lblTelefono = new JLabel("Teléfono:");
	        lblTelefono.setBounds(20, 120, 120, 25);
	        panelRegistro.add(lblTelefono);
	        txtTelefono = new JTextField();
	        txtTelefono.setBounds(140, 120, 230, 25);
	        panelRegistro.add(txtTelefono);
	       
	        panelArtista = new JPanel();
	        panelArtista.setLayout(null);
	        panelArtista.setBounds(0, 155, 400, 105);
	        panelRegistro.add(panelArtista);

	        JLabel lblNombreArtistico = new JLabel("Nombre artístico:");
	        lblNombreArtistico.setBounds(20, 0, 120, 25);
	        panelArtista.add(lblNombreArtistico);
	        txtNombreArtistico = new JTextField();
	        txtNombreArtistico.setBounds(140, 0, 230, 25);
	        panelArtista.add(txtNombreArtistico);

	        JLabel lblTipoArtista = new JLabel("Tipo de artista:");
	        lblTipoArtista.setBounds(20, 35, 120, 25);
	        panelArtista.add(lblTipoArtista);
	        cmbTipoArtista = new JComboBox<String>();
	        cmbTipoArtista.setModel(new DefaultComboBoxModel<String>(
	                new String[] {"Cantante", "DJ", "Banda", "Grupo", "Orquesta"}));
	        cmbTipoArtista.setBounds(140, 35, 230, 25);
	        panelArtista.add(cmbTipoArtista);

	        JLabel lblGenero = new JLabel("Género musical:");
	        lblGenero.setBounds(20, 70, 120, 25);
	        panelArtista.add(lblGenero);
	        cmbGenero = new JComboBox<String>();
	        cmbGenero.setModel(new DefaultComboBoxModel<String>(
	                new String[] {"Merengue", "Bachata", "Dembow", "Salsa", "Urbano", "Pop", "Típico"}));
	        cmbGenero.setBounds(140, 70, 230, 25);
	        panelArtista.add(cmbGenero);
	      
	        panelCliente = new JPanel();
	        panelCliente.setLayout(null);
	        panelCliente.setBounds(0, 155, 400, 35);
	        panelRegistro.add(panelCliente);

	        JLabel lblTipoCliente = new JLabel("Tipo de cliente:");
	        lblTipoCliente.setBounds(20, 0, 120, 25);
	        panelCliente.add(lblTipoCliente);
	        cmbTipoCliente = new JComboBox<String>();
	        cmbTipoCliente.setModel(new DefaultComboBoxModel<String>(
	                new String[] {"Particular", "Empresa", "Discoteca", "Organizador de eventos"}));
	        cmbTipoCliente.setBounds(140, 0, 230, 25);
	        panelCliente.add(cmbTipoCliente);

	        btnRegistrar = new JButton("Registrarme");
	        btnRegistrar.setFont(new Font("Tahoma", Font.BOLD, 13));
	        btnRegistrar.setBounds(140, 275, 130, 35);
	        btnRegistrar.addActionListener(new ActionListener() {
	            public void actionPerformed(ActionEvent e) {
	                registrar();
	            }
	        });
	        panelRegistro.add(btnRegistrar);
	    
	        JButton btnVolver = new JButton("Volver");
	        btnVolver.setBounds(10, 460, 100, 30);
	        btnVolver.addActionListener(new ActionListener() {
	            public void actionPerformed(ActionEvent e) {
	                new VentanaInicio().setVisible(true);
	                dispose();
	            }
	        });
	        contentPane.add(btnVolver);

	        configurarSegunTipo();
	    }
	   
	    private void configurarSegunTipo() {
	        boolean esArtista = "ARTISTA".equals(tipo);
	        panelArtista.setVisible(esArtista);
	        panelCliente.setVisible(!esArtista);
	        btnRegistrar.setLocation(140, esArtista ? 275 : 215);
	    }
	   
	    private void iniciarSesion() {
	        String correo = txtCorreoLogin.getText().trim();
	        String clave = new String(txtClaveLogin.getPassword());

	        if (correo.isEmpty() || clave.isEmpty()) {
	            JOptionPane.showMessageDialog(this, "Escribe tu correo y contraseña.");
	            return;
	        }

	        if ("ARTISTA".equals(tipo)) {
	            Artista a = dao.loginArtista(correo, clave);
	            if (a == null) {
	                JOptionPane.showMessageDialog(this, "Correo o contraseña incorrectos (o no eres artista).");
	            } else {
	                abrirPanelArtista(a);
	            }
	        } else {
	            Cliente c = dao.loginCliente(correo, clave);
	            if (c == null) {
	                JOptionPane.showMessageDialog(this, "Correo o contraseña incorrectos (o no eres cliente).");
	            } else {
	                abrirPanelCliente(c);
	            }
	        }
	    }
	    
	    private void registrar() {
	        String nombre = txtNombre.getText().trim();
	        String correo = txtCorreo.getText().trim();
	        String clave = new String(txtClave.getPassword());
	        String telefono = txtTelefono.getText().trim();

	        if (nombre.isEmpty() || correo.isEmpty() || clave.isEmpty()) {
	            JOptionPane.showMessageDialog(this, "Nombre, correo y contraseña son obligatorios.");
	            return;
	        }
	        if (!correo.contains("@")) {
	            JOptionPane.showMessageDialog(this, "Escribe un correo válido.");
	            return;
	        }
	        if (dao.correoExiste(correo)) {
	            JOptionPane.showMessageDialog(this, "Ese correo ya está registrado.");
	            return;
	        }

	        if ("ARTISTA".equals(tipo)) {
	            String nombreArtistico = txtNombreArtistico.getText().trim();
	            if (nombreArtistico.isEmpty()) {
	                JOptionPane.showMessageDialog(this, "Escribe tu nombre artístico.");
	                return;
	            }
	            Artista a = new Artista(0, nombre, correo, clave, telefono, nombreArtistico,
	                    (String) cmbTipoArtista.getSelectedItem(), (String) cmbGenero.getSelectedItem());
	            if (dao.registrarArtista(a)) {
	                JOptionPane.showMessageDialog(this, "¡Registro exitoso!");
	                abrirPanelArtista(a);
	            }
	        } else {
	            Cliente c = new Cliente(0, nombre, correo, clave, telefono,
	                    (String) cmbTipoCliente.getSelectedItem());
	            if (dao.registrarCliente(c)) {
	                JOptionPane.showMessageDialog(this, "¡Registro exitoso!");
	                abrirPanelCliente(c);
	            }
	        }
	    }
	  
	    private void abrirPanelArtista(Artista a) {
	        new PanelArtista(a).setVisible(true);
	        dispose();
	    }

	    private void abrirPanelCliente(Cliente c) {
	        new PanelCliente(c).setVisible(true);
	        dispose();
	    }
	}

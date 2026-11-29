package vista;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import datos.ArtistaDAO;
import datos.EventoDAO;
import modelo.Artista;
import modelo.Evento;
import datos.PagoDAO;

public class PanelArtista extends JFrame {

    private Artista artista;
    private ArtistaDAO artistaDAO = new ArtistaDAO();
    private EventoDAO eventoDAO = new EventoDAO();
    private PagoDAO pagoDAO = new PagoDAO();

    private JComboBox<String> cmbTipoEvento;
    private JTextField txtPrecio;
    private DefaultTableModel modeloPrecios;

    private JTextField txtFecha;
    private JComboBox<String> cmbEstado;
    private JTable tablaFechas;
    private DefaultTableModel modeloFechas;

    private JTable tablaSolicitudes;
    private DefaultTableModel modeloSolicitudes;
    private ArrayList<Evento> listaEventos = new ArrayList<>();   // misma posición que las filas de la tabla

    public PanelArtista(Artista artista) {
        this.artista = artista;
        setTitle("Panel del artista");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 640, 480);
        setLocationRelativeTo(null);
        getContentPane().setLayout(null);

        JLabel lblTitulo = new JLabel("Artista: " + artista.resumen());
        lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblTitulo.setBounds(15, 8, 450, 25);
        getContentPane().add(lblTitulo);

        JButton btnSalir = new JButton("Cerrar sesión");
        btnSalir.setBounds(500, 8, 115, 25);
        btnSalir.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new VentanaInicio().setVisible(true);
                dispose();
            }
        });
        getContentPane().add(btnSalir);

        JTabbedPane pestanas = new JTabbedPane();
        pestanas.setBounds(10, 40, 610, 390);
        getContentPane().add(pestanas);
        pestanas.addTab("Precios", crearPestanaPrecios());
        pestanas.addTab("Disponibilidad", crearPestanaFechas());
        pestanas.addTab("Solicitudes", crearPestanaSolicitudes());

        cargarPrecios();
        cargarFechas();
        cargarSolicitudes();
    }

    private JPanel crearPestanaPrecios() {
        JPanel p = new JPanel();
        p.setLayout(null);

        JLabel lblTipo = new JLabel("Tipo de evento:");
        lblTipo.setBounds(20, 20, 110, 25);
        p.add(lblTipo);

        cmbTipoEvento = new JComboBox<String>(new String[] {
                "Boda", "Cumpleaños", "Corporativo", "Discoteca", "Festival", "Fiesta privada"});
        cmbTipoEvento.setBounds(140, 20, 200, 25);
        p.add(cmbTipoEvento);

        JLabel lblPrecio = new JLabel("Precio en DOP:");
        lblPrecio.setBounds(20, 55, 110, 25);
        p.add(lblPrecio);

        txtPrecio = new JTextField();
        txtPrecio.setBounds(140, 55, 200, 25);
        p.add(txtPrecio);

        JButton btnGuardar = new JButton("Guardar precio");
        btnGuardar.setBounds(140, 90, 200, 30);
        btnGuardar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                guardarPrecio();
            }
        });
        p.add(btnGuardar);

        modeloPrecios = new DefaultTableModel(new String[] {"Tipo de evento", "Precio (DOP)"}, 0);
        Tablas.crear(modeloPrecios, p, 20, 140, 560, 190);
        return p;
    }

    private void guardarPrecio() {
        double monto;
        try {
            monto = Double.parseDouble(txtPrecio.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Escribe un precio válido (usa punto para decimales, ej: 25000.50).");
            return;
        }
        if (monto <= 0) {
            JOptionPane.showMessageDialog(this, "El precio debe ser mayor que cero.");
            return;
        }
        String tipo = (String) cmbTipoEvento.getSelectedItem();
        if (artistaDAO.guardarPrecio(artista.getId(), tipo, monto)) {
            txtPrecio.setText("");
            cargarPrecios();
        }
    }

    private void cargarPrecios() {
        modeloPrecios.setRowCount(0);  
        for (String[] fila : artistaDAO.obtenerPrecios(artista.getId())) {
            modeloPrecios.addRow(fila);
        }
    }

    private JPanel crearPestanaFechas() {
        JPanel p = new JPanel();
        p.setLayout(null);

        JLabel lblFecha = new JLabel("Fecha (AAAA-MM-DD):");
        lblFecha.setBounds(20, 20, 140, 25);
        p.add(lblFecha);

        txtFecha = new JTextField();
        txtFecha.setBounds(170, 20, 150, 25);
        p.add(txtFecha);

        JLabel lblEstado = new JLabel("Estado:");
        lblEstado.setBounds(20, 55, 140, 25);
        p.add(lblEstado);

        cmbEstado = new JComboBox<String>(new String[] {"DISPONIBLE", "OCUPADA"});
        cmbEstado.setBounds(170, 55, 150, 25);
        p.add(cmbEstado);

        JButton btnGuardar = new JButton("Guardar fecha");
        btnGuardar.setBounds(340, 20, 200, 25);
        btnGuardar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                guardarFecha();
            }
        });
        p.add(btnGuardar);

        JButton btnQuitar = new JButton("Quitar fecha seleccionada");
        btnQuitar.setBounds(340, 55, 200, 25);
        btnQuitar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                quitarFecha();
            }
        });
        p.add(btnQuitar);

        modeloFechas = new DefaultTableModel(new String[] {"Fecha", "Estado"}, 0);
        tablaFechas = crearTabla(modeloFechas, p, 20, 100, 560, 230);
        return p;
    }

    private void guardarFecha() {
        LocalDate fecha;
        try {
            fecha = LocalDate.parse(txtFecha.getText().trim());
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this, "Escribe la fecha así: AAAA-MM-DD (ejemplo: 2027-01-15).");
            return;
        }
        if (fecha.isBefore(LocalDate.now())) {
            JOptionPane.showMessageDialog(this, "La fecha no puede ser anterior a hoy.");
            return;
        }
        String estado = (String) cmbEstado.getSelectedItem();
        if (artistaDAO.guardarFecha(artista.getId(), fecha.toString(), estado)) {
            txtFecha.setText("");
            cargarFechas();
        }
    }

    private void quitarFecha() {
        int fila = tablaFechas.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona una fecha de la tabla.");
            return;
        }
        String fecha = (String) modeloFechas.getValueAt(fila, 0);
        if (artistaDAO.quitarFecha(artista.getId(), fecha)) {
            cargarFechas();
        }
    }

    private void cargarFechas() {
        modeloFechas.setRowCount(0);
        for (String[] fila : artistaDAO.obtenerFechas(artista.getId())) {
            modeloFechas.addRow(fila);
        }
    }

    private JPanel crearPestanaSolicitudes() {
        JPanel p = new JPanel();
        p.setLayout(null);

        modeloSolicitudes = new DefaultTableModel(
                new String[] {"Cliente", "Evento", "Fecha", "Total", "Pago", "Estado", "¿Se presenta?"}, 0);
        tablaSolicitudes = crearTabla(modeloSolicitudes, p, 10, 10, 580, 270);

        JButton btnAceptar = new JButton("Aceptar");
        btnAceptar.setBounds(10, 295, 120, 30);
        btnAceptar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                responderSolicitud(true);
            }
        });
        p.add(btnAceptar);

        JButton btnRechazar = new JButton("Rechazar");
        btnRechazar.setBounds(140, 295, 120, 30);
        btnRechazar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                responderSolicitud(false);
            }
        });
        p.add(btnRechazar);

        JButton btnActualizar = new JButton("Actualizar");
        btnActualizar.setBounds(470, 295, 120, 30);
        btnActualizar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cargarSolicitudes();
            }
        });
        p.add(btnActualizar);

        return p;
    }

    private void cargarSolicitudes() {
        listaEventos = eventoDAO.solicitudesDeArtista(artista.getId());
        modeloSolicitudes.setRowCount(0);
        for (Evento ev : listaEventos) {
            String pago = ev.getFormaPago().equals("COMPLETO") ? "100 %" : "3 cuotas (40-40-20)";
            String sePresenta = "NO";
            if (ev.getEstado().equals("ACEPTADA") && pagoDAO.totalmentePagado(ev.getId())) {
                sePresenta = "SÍ";
            }
            modeloSolicitudes.addRow(new Object[] {
                    ev.getNombreCliente(), ev.getTipoEvento(), ev.getFecha(),
                    String.format("%.2f %s", ev.getTotal(), ev.getMoneda()), pago, ev.getEstado(), sePresenta });
        }
    }

    private void responderSolicitud(boolean aceptar) {
        int fila = tablaSolicitudes.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona una solicitud de la tabla.");
            return;
        }
        Evento ev = listaEventos.get(fila);
        if (!ev.getEstado().equals("PENDIENTE")) {
            JOptionPane.showMessageDialog(this, "Esa solicitud ya fue respondida.");
            return;
        }

        if (aceptar) {
            if (artistaDAO.estaOcupada(artista.getId(), ev.getFecha())) {
                JOptionPane.showMessageDialog(this, "Ya tienes esa fecha ocupada. No puedes aceptar esta solicitud.");
                return;
            }
            if (eventoDAO.aceptar(ev)) {
                JOptionPane.showMessageDialog(this, "Solicitud aceptada. La fecha quedó ocupada.");
            }
        } else {
            if (eventoDAO.rechazar(ev.getId())) {
                JOptionPane.showMessageDialog(this, "Solicitud rechazada.");
            }
        }
        cargarSolicitudes();
        cargarFechas();   
    }

  
    private JTable crearTabla(DefaultTableModel modelo, JPanel panel, int x, int y, int ancho, int alto) {
        JTable tabla = new JTable(modelo);
        tabla.setDefaultEditor(Object.class, null);                   
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);   
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBounds(x, y, ancho, alto);
        panel.add(scroll);
        return tabla;
    }
}
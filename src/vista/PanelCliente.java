package vista;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import datos.ArtistaDAO;
import datos.EventoDAO;
import datos.PagoDAO;
import modelo.Artista;
import modelo.Cliente;
import modelo.Evento;
import modelo.Moneda;

public class PanelCliente extends JFrame {

    private Cliente cliente;
    private ArtistaDAO artistaDAO = new ArtistaDAO();
    private EventoDAO eventoDAO = new EventoDAO();
    private PagoDAO pagoDAO = new PagoDAO();

    private JTabbedPane pestanas;

    private JTextField txtBuscar;
    private JComboBox<String> cmbGeneroFiltro;
    private JComboBox<String> cmbTipoFiltro;
    private JTable tablaArtistas;
    private DefaultTableModel modeloArtistas;
    private ArrayList<Artista> listaArtistas = new ArrayList<>();   // misma posición que las filas

    private Artista artistaElegido;
    private JLabel lblArtistaElegido;
    private DefaultTableModel modeloPreciosArtista;
    private DefaultTableModel modeloFechasArtista;
    private JComboBox<String> cmbTipoEvento;
    private JComboBox<String> cmbFecha;
    private JComboBox<String> cmbMoneda;
    private JComboBox<String> cmbForma;
    private JLabel lblTotal;
    private JLabel lblCuotas;

    private JTable tablaPagos;
    private DefaultTableModel modeloPagos;
    private ArrayList<Evento> listaEventos = new ArrayList<>();

    public PanelCliente(Cliente cliente) {
        this.cliente = cliente;
        setTitle("Panel del cliente");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 700, 520);
        setLocationRelativeTo(null);
        getContentPane().setLayout(null);

        JLabel lblTitulo = new JLabel("Cliente: " + cliente.getNombre() + " (" + cliente.getTipoCliente() + ")");
        lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblTitulo.setBounds(15, 8, 500, 25);
        getContentPane().add(lblTitulo);

        JButton btnSalir = new JButton("Cerrar sesión");
        btnSalir.setBounds(560, 8, 115, 25);
        btnSalir.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new VentanaInicio().setVisible(true);
                dispose();
            }
        });
        getContentPane().add(btnSalir);

        pestanas = new JTabbedPane();
        pestanas.setBounds(10, 40, 670, 440);
        getContentPane().add(pestanas);
        pestanas.addTab("Catálogo", crearPestanaCatalogo());
        pestanas.addTab("Contratar", crearPestanaContratar());
        pestanas.addTab("Mis pagos", crearPestanaPagos());

        buscarArtistas();
        cargarMisContrataciones();
    }

    private JPanel crearPestanaCatalogo() {
        JPanel p = new JPanel();
        p.setLayout(null);

        JLabel lblNombre = new JLabel("Nombre artístico:");
        lblNombre.setBounds(15, 8, 130, 20);
        p.add(lblNombre);
        txtBuscar = new JTextField();
        txtBuscar.setBounds(15, 30, 160, 25);
        p.add(txtBuscar);

        JLabel lblGenero = new JLabel("Género:");
        lblGenero.setBounds(190, 8, 100, 20);
        p.add(lblGenero);
        cmbGeneroFiltro = new JComboBox<String>(new String[] {
                "Todos", "Merengue", "Bachata", "Dembow", "Salsa", "Urbano", "Pop", "Típico"});
        cmbGeneroFiltro.setBounds(190, 30, 140, 25);
        p.add(cmbGeneroFiltro);

        JLabel lblTipo = new JLabel("Tipo de artista:");
        lblTipo.setBounds(345, 8, 110, 20);
        p.add(lblTipo);
        cmbTipoFiltro = new JComboBox<String>(new String[] {
                "Todos", "Cantante", "DJ", "Banda", "Grupo", "Orquesta"});
        cmbTipoFiltro.setBounds(345, 30, 140, 25);
        p.add(cmbTipoFiltro);

        JButton btnBuscar = new JButton("Buscar");
        btnBuscar.setBounds(500, 30, 130, 25);
        btnBuscar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                buscarArtistas();
            }
        });
        p.add(btnBuscar);

        modeloArtistas = new DefaultTableModel(new String[] {"Artista", "Tipo", "Género"}, 0);
        tablaArtistas = Tablas.crear(modeloArtistas, p, 15, 70, 630, 250);

        JButton btnElegir = new JButton("Ver precios y contratar");
        btnElegir.setFont(new Font("Tahoma", Font.BOLD, 12));
        btnElegir.setBounds(15, 335, 220, 32);
        btnElegir.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                elegirArtista();
            }
        });
        p.add(btnElegir);

        return p;
    }

    private void buscarArtistas() {
        listaArtistas = artistaDAO.buscarArtistas(txtBuscar.getText().trim(),
                (String) cmbGeneroFiltro.getSelectedItem(), (String) cmbTipoFiltro.getSelectedItem());
        modeloArtistas.setRowCount(0);
        for (Artista a : listaArtistas) {
            modeloArtistas.addRow(new Object[] { a.getNombreArtistico(), a.getTipoArtista(), a.getGenero() });
        }
    }

    private void elegirArtista() {
        int fila = tablaArtistas.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un artista de la tabla.");
            return;
        }
        artistaElegido = listaArtistas.get(fila);
        cargarDetalleArtista();
        pestanas.setSelectedIndex(1);  
    }

    private JPanel crearPestanaContratar() {
        JPanel p = new JPanel();
        p.setLayout(null);

        lblArtistaElegido = new JLabel("Primero elige un artista en el Catálogo.");
        lblArtistaElegido.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblArtistaElegido.setBounds(15, 8, 630, 25);
        p.add(lblArtistaElegido);

        JLabel lblPrecios = new JLabel("Precios del artista");
        lblPrecios.setBounds(15, 38, 200, 20);
        p.add(lblPrecios);
        modeloPreciosArtista = new DefaultTableModel(new String[] {"Evento", "Precio (DOP)"}, 0);
        Tablas.crear(modeloPreciosArtista, p, 15, 60, 310, 110);

        JLabel lblFechas = new JLabel("Fechas del artista");
        lblFechas.setBounds(340, 38, 200, 20);
        p.add(lblFechas);
        modeloFechasArtista = new DefaultTableModel(new String[] {"Fecha", "Estado"}, 0);
        Tablas.crear(modeloFechasArtista, p, 340, 60, 305, 110);

        JLabel lblTipo = new JLabel("Tipo de evento:");
        lblTipo.setBounds(15, 190, 120, 25);
        p.add(lblTipo);
        cmbTipoEvento = new JComboBox<String>();
        cmbTipoEvento.setBounds(140, 190, 190, 25);
        p.add(cmbTipoEvento);

        JLabel lblFecha = new JLabel("Fecha disponible:");
        lblFecha.setBounds(15, 225, 120, 25);
        p.add(lblFecha);
        cmbFecha = new JComboBox<String>();
        cmbFecha.setBounds(140, 225, 190, 25);
        p.add(cmbFecha);

        JLabel lblMoneda = new JLabel("Moneda:");
        lblMoneda.setBounds(15, 260, 120, 25);
        p.add(lblMoneda);
        cmbMoneda = new JComboBox<String>(Moneda.LISTA);
        cmbMoneda.setBounds(140, 260, 190, 25);
        p.add(cmbMoneda);

        JLabel lblForma = new JLabel("Forma de pago:");
        lblForma.setBounds(15, 295, 120, 25);
        p.add(lblForma);
        cmbForma = new JComboBox<String>(new String[] {"Pago completo (100 %)", "3 cuotas (40 % - 40 % - 20 %)"});
        cmbForma.setBounds(140, 295, 190, 25);
        p.add(cmbForma);

        JButton btnCalcular = new JButton("Calcular precio");
        btnCalcular.setBounds(370, 190, 270, 30);
        btnCalcular.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                calcularTotal();
            }
        });
        p.add(btnCalcular);

        lblTotal = new JLabel("Total: ---");
        lblTotal.setFont(new Font("Tahoma", Font.BOLD, 16));
        lblTotal.setBounds(370, 230, 275, 28);
        p.add(lblTotal);

        lblCuotas = new JLabel("");
        lblCuotas.setBounds(370, 260, 275, 25);
        p.add(lblCuotas);

        JButton btnEnviar = new JButton("Enviar solicitud");
        btnEnviar.setFont(new Font("Tahoma", Font.BOLD, 13));
        btnEnviar.setBounds(370, 295, 270, 35);
        btnEnviar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                enviarSolicitud();
            }
        });
        p.add(btnEnviar);

        return p;
    }

    private void cargarDetalleArtista() {
        lblArtistaElegido.setText("Artista: " + artistaElegido.resumen());
        lblTotal.setText("Total: ---");
        lblCuotas.setText("");

        modeloPreciosArtista.setRowCount(0);
        cmbTipoEvento.removeAllItems();
        for (String[] fila : artistaDAO.obtenerPrecios(artistaElegido.getId())) {
            modeloPreciosArtista.addRow(fila);
            cmbTipoEvento.addItem(fila[0]);     
        }

        modeloFechasArtista.setRowCount(0);
        cmbFecha.removeAllItems();
        for (String[] fila : artistaDAO.obtenerFechas(artistaElegido.getId())) {
            modeloFechasArtista.addRow(fila);
            boolean esFutura = !LocalDate.parse(fila[0]).isBefore(LocalDate.now());
            if (fila[1].equals("DISPONIBLE") && esFutura) {
                cmbFecha.addItem(fila[0]);        
            }
        }
    }

    private double calcularTotal() {
        if (artistaElegido == null) {
            JOptionPane.showMessageDialog(this, "Primero elige un artista en el Catálogo.");
            return -1;
        }
        if (cmbTipoEvento.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Este artista todavía no tiene precios registrados.");
            return -1;
        }
        if (cmbFecha.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Este artista no tiene fechas disponibles.");
            return -1;
        }

        double precioDop = artistaDAO.obtenerPrecio(artistaElegido.getId(), (String) cmbTipoEvento.getSelectedItem());
        if (precioDop <= 0) {
            JOptionPane.showMessageDialog(this, "No se pudo obtener el precio.");
            return -1;
        }

        String moneda = (String) cmbMoneda.getSelectedItem();
        double total = Moneda.convertir(precioDop, moneda);
        lblTotal.setText(String.format("Total: %.2f %s", total, moneda));

        if (cmbForma.getSelectedIndex() == 0) {
            lblCuotas.setText("Se paga todo de una vez.");
        } else {
            double c1 = Moneda.redondear(total * 0.40);
            double c2 = Moneda.redondear(total * 0.40);
            double c3 = Moneda.redondear(total - c1 - c2);
            lblCuotas.setText(String.format("Cuotas: %.2f + %.2f + %.2f", c1, c2, c3));
        }
        return total;
    }

    private void enviarSolicitud() {
        double total = calcularTotal();
        if (total < 0) return;

        String forma = (cmbForma.getSelectedIndex() == 0) ? "COMPLETO" : "CUOTAS";
        Evento ev = new Evento(0, cliente.getId(), artistaElegido.getId(), cliente.getNombre(),
                (String) cmbTipoEvento.getSelectedItem(), (String) cmbFecha.getSelectedItem(),
                (String) cmbMoneda.getSelectedItem(), total, forma, "PENDIENTE");

        if (eventoDAO.crear(ev)) {
            JOptionPane.showMessageDialog(this, "Solicitud enviada. Espera la respuesta del artista.");
            cargarMisContrataciones();
            pestanas.setSelectedIndex(2); 
        }
    }

    private JPanel crearPestanaPagos() {
        JPanel p = new JPanel();
        p.setLayout(null);

        modeloPagos = new DefaultTableModel(
                new String[] {"Artista", "Evento", "Fecha", "Total", "Estado", "Pagos", "¿Se presenta?"}, 0);
        tablaPagos = Tablas.crear(modeloPagos, p, 10, 10, 640, 270);

        JButton btnPagar = new JButton("Pagar siguiente cuota");
        btnPagar.setFont(new Font("Tahoma", Font.BOLD, 12));
        btnPagar.setBounds(10, 295, 210, 32);
        btnPagar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                pagarSiguienteCuota();
            }
        });
        p.add(btnPagar);

        JButton btnActualizar = new JButton("Actualizar");
        btnActualizar.setBounds(530, 295, 120, 32);
        btnActualizar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cargarMisContrataciones();
            }
        });
        p.add(btnActualizar);

        JLabel lblRegla = new JLabel("Regla: el artista no se presenta hasta recibir el 100 % del pago (pagos simulados).");
        lblRegla.setBounds(10, 340, 640, 25);
        p.add(lblRegla);

        return p;
    }

    private void cargarMisContrataciones() {
        listaEventos = eventoDAO.eventosDeCliente(cliente.getId());
        modeloPagos.setRowCount(0);
        for (Evento ev : listaEventos) {
            String pagos = "-";
            String sePresenta = "NO";
            if (ev.getEstado().equals("ACEPTADA")) {
                int hechos = pagoDAO.contar(ev.getId(), true);
                int faltan = pagoDAO.contar(ev.getId(), false);
                pagos = hechos + " de " + (hechos + faltan);
                if (pagoDAO.totalmentePagado(ev.getId())) {
                    sePresenta = "SÍ";
                }
            }
            modeloPagos.addRow(new Object[] {
                    ev.getNombreArtista(), ev.getTipoEvento(), ev.getFecha(),
                    String.format("%.2f %s", ev.getTotal(), ev.getMoneda()), ev.getEstado(), pagos, sePresenta });
        }
    }

    private void pagarSiguienteCuota() {
        int fila = tablaPagos.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un evento de la tabla.");
            return;
        }
        Evento ev = listaEventos.get(fila);
        if (!ev.getEstado().equals("ACEPTADA")) {
            JOptionPane.showMessageDialog(this, "Solo puedes pagar eventos aceptados por el artista.\nEstado actual: " + ev.getEstado());
            return;
        }

        double[] siguiente = pagoDAO.siguientePago(ev.getId());
        if (siguiente == null) {
            JOptionPane.showMessageDialog(this, "Este evento ya está pagado al 100 %.");
            return;
        }
        int numero = (int) siguiente[0];
        double monto = siguiente[1];

        String mensaje = descripcionCuota(ev.getFormaPago(), numero)
                + String.format("\nMonto: %.2f %s", monto, ev.getMoneda())
                + "\n\n(Pago simulado) ¿Confirmar el pago?";
        int respuesta = JOptionPane.showConfirmDialog(this, mensaje, "Confirmar pago", JOptionPane.YES_NO_OPTION);
        if (respuesta != JOptionPane.YES_OPTION) return;

        if (pagoDAO.pagarCuota(ev.getId(), numero)) {
            if (pagoDAO.totalmentePagado(ev.getId())) {
                JOptionPane.showMessageDialog(this, "Pago registrado. El evento está pagado al 100 %:\nel artista ya puede presentarse.");
            } else {
                JOptionPane.showMessageDialog(this, "Pago registrado.");
            }
            cargarMisContrataciones();
        }
    }

    private String descripcionCuota(String formaPago, int numero) {
        if (formaPago.equals("COMPLETO")) {
            return "Pago completo (100 %)";
        }
        if (numero == 1) return "Cuota 1 de 3 (40 %): reserva de la fecha";
        if (numero == 2) return "Cuota 2 de 3 (40 %): antes del evento";
        return "Cuota 3 de 3 (20 %): cuando llegue el artista, antes de subir a tarima";
    }
}
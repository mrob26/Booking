package datos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import modelo.Evento;

public class EventoDAO {
	public ArrayList<Evento> solicitudesDeArtista(int idArtista) {
        ArrayList<Evento> lista = new ArrayList<>();
        String sql = "SELECT e.id, e.id_cliente, e.id_artista, u.nombre, e.tipo_evento, e.fecha, "
                   + "e.moneda, e.total, e.forma_pago, e.estado "
                   + "FROM evento e JOIN usuario u ON u.id = e.id_cliente "
                   + "WHERE e.id_artista = ? "
                   + "ORDER BY (e.estado = 'PENDIENTE') DESC, e.fecha";
        try (Connection con = Conexion.obtener()) {
            if (con == null) return lista;
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, idArtista);
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    lista.add(new Evento(rs.getInt("id"), rs.getInt("id_cliente"), rs.getInt("id_artista"),
                            rs.getString("nombre"), rs.getString("tipo_evento"), rs.getString("fecha"),
                            rs.getString("moneda"), rs.getDouble("total"), rs.getString("forma_pago"),
                            rs.getString("estado")));
                }
            }
        } catch (SQLException e) {
            Conexion.mostrarError(e);
        }
        return lista;
    }
	
	public boolean aceptar(Evento ev) {
        if (!Conexion.ejecutar("UPDATE evento SET estado = 'ACEPTADA' WHERE id = ?", ev.getId())) {
            return false;
        }

        if (ev.getFormaPago().equals("COMPLETO")) {
            crearPago(ev.getId(), 1, ev.getTotal());                 // 100 %
        } else {
            double cuota1 = redondear(ev.getTotal() * 0.40);         // 40 % (reserva)
            double cuota2 = redondear(ev.getTotal() * 0.40);         // 40 % (antes del evento)
            double cuota3 = redondear(ev.getTotal() - cuota1 - cuota2); // 20 % (al llegar el artista)
            crearPago(ev.getId(), 1, cuota1);
            crearPago(ev.getId(), 2, cuota2);
            crearPago(ev.getId(), 3, cuota3);
        }

        return new ArtistaDAO().guardarFecha(ev.getIdArtista(), ev.getFecha(), "OCUPADA");
    }

    public boolean rechazar(int idEvento) {
        return Conexion.ejecutar("UPDATE evento SET estado = 'RECHAZADA' WHERE id = ?", idEvento);
    }
    
    private void crearPago(int idEvento, int numeroCuota, double monto) {
        Conexion.ejecutar("INSERT INTO pago (id_evento, numero_cuota, monto, pagado) VALUES (?, ?, ?, FALSE)",
                idEvento, numeroCuota, monto);
    }

    private double redondear(double valor) {
        return Math.round(valor * 100) / 100.0;  
    }
    
    public boolean crear(Evento ev) {
        return Conexion.ejecutar("INSERT INTO evento (id_cliente, id_artista, tipo_evento, fecha, moneda, "
                + "total, forma_pago, estado) VALUES (?, ?, ?, ?, ?, ?, ?, 'PENDIENTE')",
                ev.getIdCliente(), ev.getIdArtista(), ev.getTipoEvento(), ev.getFecha(),
                ev.getMoneda(), ev.getTotal(), ev.getFormaPago());
    }

    // Todos los eventos de un cliente, con el nombre artístico del artista
    public ArrayList<Evento> eventosDeCliente(int idCliente) {
        ArrayList<Evento> lista = new ArrayList<>();
        String sql = "SELECT e.id, e.id_cliente, e.id_artista, a.nombre_artistico, e.tipo_evento, e.fecha, "
                   + "e.moneda, e.total, e.forma_pago, e.estado "
                   + "FROM evento e JOIN artista a ON a.id_usuario = e.id_artista "
                   + "WHERE e.id_cliente = ? ORDER BY e.fecha";
        try (Connection con = Conexion.obtener()) {
            if (con == null) return lista;
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, idCliente);
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    Evento ev = new Evento(rs.getInt("id"), rs.getInt("id_cliente"), rs.getInt("id_artista"),
                            "", rs.getString("tipo_evento"), rs.getString("fecha"),
                            rs.getString("moneda"), rs.getDouble("total"), rs.getString("forma_pago"),
                            rs.getString("estado"));
                    ev.setNombreArtista(rs.getString("nombre_artistico"));
                    lista.add(ev);
                }
            }
        } catch (SQLException e) {
            Conexion.mostrarError(e);
        }
        return lista;
    }
}

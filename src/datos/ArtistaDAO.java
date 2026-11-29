package datos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import modelo.Artista;

public class ArtistaDAO {
	public boolean guardarPrecio(int idArtista, String tipoEvento, double monto) {
        Conexion.ejecutar("DELETE FROM precio WHERE id_artista = ? AND tipo_evento = ?",
                idArtista, tipoEvento);
        return Conexion.ejecutar("INSERT INTO precio (id_artista, tipo_evento, monto_dop) VALUES (?, ?, ?)",
                idArtista, tipoEvento, monto);
    }
	
	  public ArrayList<String[]> obtenerPrecios(int idArtista) {
	        ArrayList<String[]> lista = new ArrayList<>();
	        String sql = "SELECT tipo_evento, monto_dop FROM precio WHERE id_artista = ? ORDER BY tipo_evento";
	        try (Connection con = Conexion.obtener()) {
	            if (con == null) return lista;
	            try (PreparedStatement ps = con.prepareStatement(sql)) {
	                ps.setInt(1, idArtista);
	                ResultSet rs = ps.executeQuery();
	                while (rs.next()) {
	                    lista.add(new String[] { rs.getString("tipo_evento"),
	                                             String.format("%.2f", rs.getDouble("monto_dop")) });
	                }
	            }
	        } catch (SQLException e) {
	            Conexion.mostrarError(e);
	        }
	        return lista;
	    }
	  
	  public boolean guardarFecha(int idArtista, String fecha, String estado) {
	        Conexion.ejecutar("DELETE FROM fecha_artista WHERE id_artista = ? AND fecha = ?",
	                idArtista, fecha);
	        return Conexion.ejecutar("INSERT INTO fecha_artista (id_artista, fecha, estado) VALUES (?, ?, ?)",
	                idArtista, fecha, estado);
	    }

	    public boolean quitarFecha(int idArtista, String fecha) {
	        return Conexion.ejecutar("DELETE FROM fecha_artista WHERE id_artista = ? AND fecha = ?",
	                idArtista, fecha);
	    }
	    
	    public ArrayList<String[]> obtenerFechas(int idArtista) {
	        ArrayList<String[]> lista = new ArrayList<>();
	        String sql = "SELECT fecha, estado FROM fecha_artista WHERE id_artista = ? ORDER BY fecha";
	        try (Connection con = Conexion.obtener()) {
	            if (con == null) return lista;
	            try (PreparedStatement ps = con.prepareStatement(sql)) {
	                ps.setInt(1, idArtista);
	                ResultSet rs = ps.executeQuery();
	                while (rs.next()) {
	                    lista.add(new String[] { rs.getString("fecha"), rs.getString("estado") });
	                }
	            }
	        } catch (SQLException e) {
	            Conexion.mostrarError(e);
	        }
	        return lista;
	    }
	    public boolean estaOcupada(int idArtista, String fecha) {
	        String sql = "SELECT id FROM fecha_artista WHERE id_artista = ? AND fecha = ? AND estado = 'OCUPADA'";
	        try (Connection con = Conexion.obtener()) {
	            if (con == null) return true;  
	            try (PreparedStatement ps = con.prepareStatement(sql)) {
	                ps.setInt(1, idArtista);
	                ps.setString(2, fecha);
	                return ps.executeQuery().next();
	            }
	        } catch (SQLException e) {
	            Conexion.mostrarError(e);
	            return true;
	        }
	    }
	    public ArrayList<Artista> buscarArtistas(String nombre, String genero, String tipo) {
	        ArrayList<Artista> lista = new ArrayList<>();
	        String sql = "SELECT u.id, u.nombre, u.correo, u.telefono, "
	                   + "a.nombre_artistico, a.tipo_artista, a.genero "
	                   + "FROM usuario u JOIN artista a ON a.id_usuario = u.id "
	                   + "WHERE a.nombre_artistico LIKE ? "
	                   + "AND (? = 'Todos' OR a.genero = ?) "
	                   + "AND (? = 'Todos' OR a.tipo_artista = ?) "
	                   + "ORDER BY a.nombre_artistico";
	        try (Connection con = Conexion.obtener()) {
	            if (con == null) return lista;
	            try (PreparedStatement ps = con.prepareStatement(sql)) {
	                ps.setString(1, "%" + nombre + "%");
	                ps.setString(2, genero);
	                ps.setString(3, genero);
	                ps.setString(4, tipo);
	                ps.setString(5, tipo);
	                ResultSet rs = ps.executeQuery();
	                while (rs.next()) {	                   
	                    lista.add(new Artista(rs.getInt("id"), rs.getString("nombre"), rs.getString("correo"),
	                            "", rs.getString("telefono"), rs.getString("nombre_artistico"),
	                            rs.getString("tipo_artista"), rs.getString("genero")));
	                }
	            }
	        } catch (SQLException e) {
	            Conexion.mostrarError(e);
	        }
	        return lista;
	    }

	    public double obtenerPrecio(int idArtista, String tipoEvento) {
	        String sql = "SELECT monto_dop FROM precio WHERE id_artista = ? AND tipo_evento = ?";
	        try (Connection con = Conexion.obtener()) {
	            if (con == null) return -1;
	            try (PreparedStatement ps = con.prepareStatement(sql)) {
	                ps.setInt(1, idArtista);
	                ps.setString(2, tipoEvento);
	                ResultSet rs = ps.executeQuery();
	                if (rs.next()) {
	                    return rs.getDouble("monto_dop");
	                }
	            }
	        } catch (SQLException e) {
	            Conexion.mostrarError(e);
	        }
	        return -1;
	    }
}

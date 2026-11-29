package datos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.swing.JOptionPane;

import modelo.Artista;
import modelo.Cliente;
import modelo.Usuario;

public class UsuarioDAO {
	 public boolean correoExiste(String correo) {
	        String sql = "SELECT id FROM usuario WHERE correo = ?";
	        try (Connection con = Conexion.obtener()) {
	            if (con == null) return true;   
	            try (PreparedStatement ps = con.prepareStatement(sql)) {
	                ps.setString(1, correo);
	                ResultSet rs = ps.executeQuery();
	                return rs.next();           
	            }
	        } catch (SQLException e) {
	            mostrarError(e);
	            return true;
	        }
	    }

	    public boolean registrarArtista(Artista a) {
	        String sql = "INSERT INTO artista (id_usuario, nombre_artistico, tipo_artista, genero) "
	                   + "VALUES (?, ?, ?, ?)";
	        try (Connection con = Conexion.obtener()) {
	            if (con == null) return false;
	            int id = insertarUsuario(con, a, "ARTISTA");
	            try (PreparedStatement ps = con.prepareStatement(sql)) {
	                ps.setInt(1, id);
	                ps.setString(2, a.getNombreArtistico());
	                ps.setString(3, a.getTipoArtista());
	                ps.setString(4, a.getGenero());
	                ps.executeUpdate();
	            }
	            a.setId(id);
	            return true;
	        } catch (SQLException e) {
	            mostrarError(e);
	            return false;
	        }
	    }

	    public boolean registrarCliente(Cliente c) {
	        String sql = "INSERT INTO cliente (id_usuario, tipo_cliente) VALUES (?, ?)";
	        try (Connection con = Conexion.obtener()) {
	            if (con == null) return false;
	            int id = insertarUsuario(con, c, "CLIENTE");
	            try (PreparedStatement ps = con.prepareStatement(sql)) {
	                ps.setInt(1, id);
	                ps.setString(2, c.getTipoCliente());
	                ps.executeUpdate();
	            }
	            c.setId(id);
	            return true;
	        } catch (SQLException e) {
	            mostrarError(e);
	            return false;
	        }
	    }

	   
	    public Artista loginArtista(String correo, String clave) {
	        String sql = "SELECT u.id, u.nombre, u.telefono, a.nombre_artistico, a.tipo_artista, a.genero "
	                   + "FROM usuario u JOIN artista a ON a.id_usuario = u.id "
	                   + "WHERE u.correo = ? AND u.clave = ?";
	        try (Connection con = Conexion.obtener()) {
	            if (con == null) return null;
	            try (PreparedStatement ps = con.prepareStatement(sql)) {
	                ps.setString(1, correo);
	                ps.setString(2, clave);
	                ResultSet rs = ps.executeQuery();
	                if (rs.next()) {
	                    return new Artista(rs.getInt("id"), rs.getString("nombre"), correo, clave,
	                            rs.getString("telefono"), rs.getString("nombre_artistico"),
	                            rs.getString("tipo_artista"), rs.getString("genero"));
	                }
	            }
	        } catch (SQLException e) {
	            mostrarError(e);
	        }
	        return null;   
	    }

	    public Cliente loginCliente(String correo, String clave) {
	        String sql = "SELECT u.id, u.nombre, u.telefono, c.tipo_cliente "
	                   + "FROM usuario u JOIN cliente c ON c.id_usuario = u.id "
	                   + "WHERE u.correo = ? AND u.clave = ?";
	        try (Connection con = Conexion.obtener()) {
	            if (con == null) return null;
	            try (PreparedStatement ps = con.prepareStatement(sql)) {
	                ps.setString(1, correo);
	                ps.setString(2, clave);
	                ResultSet rs = ps.executeQuery();
	                if (rs.next()) {
	                    return new Cliente(rs.getInt("id"), rs.getString("nombre"), correo, clave,
	                            rs.getString("telefono"), rs.getString("tipo_cliente"));
	                }
	            }
	        } catch (SQLException e) {
	            mostrarError(e);
	        }
	        return null;
	    }

	    
	    private int insertarUsuario(Connection con, Usuario u, String tipo) throws SQLException {
	        String sql = "INSERT INTO usuario (nombre, correo, clave, telefono, tipo) VALUES (?, ?, ?, ?, ?)";
	        try (PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
	            ps.setString(1, u.getNombre());
	            ps.setString(2, u.getCorreo());
	            ps.setString(3, u.getClave());
	            ps.setString(4, u.getTelefono());
	            ps.setString(5, tipo);
	            ps.executeUpdate();
	            ResultSet rs = ps.getGeneratedKeys();
	            rs.next();
	            return rs.getInt(1);
	        }
	    }

	    private void mostrarError(SQLException e) {
	        JOptionPane.showMessageDialog(null, "Error en la base de datos:\n" + e.getMessage());
	    }
}

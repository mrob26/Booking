package datos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.swing.JOptionPane;

public class Conexion {
	private static final String URL = "jdbc:mysql://localhost:3306/booking_rd";
    private static final String USUARIO = "root";
    private static final String CLAVE = "tu_clave_de_mysql";   

    public static Connection obtener() {
        try {
            return DriverManager.getConnection(URL, USUARIO, CLAVE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "No se pudo conectar a la base de datos:\n" + e.getMessage());
            return null;
        }
    }
    public static boolean ejecutar(String sql, Object... datos) {
        try (Connection con = obtener()) {
            if (con == null) return false;
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                for (int i = 0; i < datos.length; i++) {
                    ps.setObject(i + 1, datos[i]);
                }
                ps.executeUpdate();
                return true;
            }
        } catch (SQLException e) {
            mostrarError(e);
            return false;
        }
    }

    public static void mostrarError(SQLException e) {
        JOptionPane.showMessageDialog(null, "Error en la base de datos:\n" + e.getMessage());
    }
}

package datos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PagoDAO {
	 public int contar(int idEvento, boolean pagado) {
	        String sql = "SELECT COUNT(*) FROM pago WHERE id_evento = ? AND pagado = ?";
	        try (Connection con = Conexion.obtener()) {
	            if (con == null) return 0;
	            try (PreparedStatement ps = con.prepareStatement(sql)) {
	                ps.setInt(1, idEvento);
	                ps.setBoolean(2, pagado);
	                ResultSet rs = ps.executeQuery();
	                rs.next();
	                return rs.getInt(1);
	            }
	        } catch (SQLException e) {
	            Conexion.mostrarError(e);
	            return 0;
	        }
	    }
	 public boolean totalmentePagado(int idEvento) {
	        return contar(idEvento, true) > 0 && contar(idEvento, false) == 0;
	    }
	  public double[] siguientePago(int idEvento) {
	        String sql = "SELECT numero_cuota, monto FROM pago "
	                   + "WHERE id_evento = ? AND pagado = FALSE ORDER BY numero_cuota LIMIT 1";
	        try (Connection con = Conexion.obtener()) {
	            if (con == null) return null;
	            try (PreparedStatement ps = con.prepareStatement(sql)) {
	                ps.setInt(1, idEvento);
	                ResultSet rs = ps.executeQuery();
	                if (rs.next()) {
	                    return new double[] { rs.getInt("numero_cuota"), rs.getDouble("monto") };
	                }
	            }
	        } catch (SQLException e) {
	            Conexion.mostrarError(e);
	        }
	        return null;
	    }

	    public boolean pagarCuota(int idEvento, int numeroCuota) {
	        return Conexion.ejecutar("UPDATE pago SET pagado = TRUE WHERE id_evento = ? AND numero_cuota = ?",
	                idEvento, numeroCuota);
	    }
	}

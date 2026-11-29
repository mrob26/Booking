package datos;

import java.sql.Connection;

public class Prueba {
	    public static void main(String[] args) {
	        Connection con = Conexion.obtener();
	        if (con != null) {
	            System.out.println("¡Conexión exitosa!");
	        }
	    }


}

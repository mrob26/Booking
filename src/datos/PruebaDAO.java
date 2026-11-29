package datos;

import modelo.Artista;
import modelo.Cliente;

public class PruebaDAO {
	public static void main(String[] args) {
        UsuarioDAO dao = new UsuarioDAO();

        
        if (!dao.correoExiste("juan@mail.com")) {
            Artista a = new Artista(0, "Juan Pérez", "juan@mail.com", "1234", "809-555-0001",
                                    "El Tigre", "Cantante", "Bachata");
            System.out.println("Artista registrado: " + dao.registrarArtista(a));
        }

        
        if (!dao.correoExiste("maria@mail.com")) {
            Cliente c = new Cliente(0, "María Gómez", "maria@mail.com", "abcd", "809-555-0002", "Empresa");
            System.out.println("Cliente registrado: " + dao.registrarCliente(c));
        }

        
        Artista art = dao.loginArtista("juan@mail.com", "1234");
        System.out.println("Login artista: " + (art != null ? art.resumen() : "FALLÓ"));

        Cliente cli = dao.loginCliente("maria@mail.com", "abcd");
        System.out.println("Login cliente: " + (cli != null ? cli.getNombre() : "FALLÓ"));

        
        Artista malo = dao.loginArtista("juan@mail.com", "clave_mala");
        System.out.println("Login con clave mala: " + (malo == null ? "Rechazado (correcto)" : "ERROR"));
    }
}

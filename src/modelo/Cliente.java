package modelo;

public class Cliente extends Usuario {
	private String tipoCliente;

    public Cliente(int id, String nombre, String correo, String clave, String telefono,
                   String tipoCliente) {
        super(id, nombre, correo, clave, telefono);
        this.tipoCliente = tipoCliente;
    }

    public String getTipoCliente() { return tipoCliente; }
    public void setTipoCliente(String tipoCliente) { this.tipoCliente = tipoCliente; }

}

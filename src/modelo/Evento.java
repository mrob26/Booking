package modelo;

public class Evento implements Mostrable{
	 private int id;
	    private int idCliente;
	    private int idArtista;
	    private String nombreCliente;
	    private String tipoEvento;
	    private String fecha;      
	    private String moneda;      
	    private double total;       
	    private String formaPago;   
	    private String estado;   
	    
	    public Evento(int id, int idCliente, int idArtista, String nombreCliente, String tipoEvento,
                String fecha, String moneda, double total, String formaPago, String estado) {
      this.id = id;
      this.idCliente = idCliente;
      this.idArtista = idArtista;
      this.nombreCliente = nombreCliente;
      this.tipoEvento = tipoEvento;
      this.fecha = fecha;
      this.moneda = moneda;
      this.total = total;
      this.formaPago = formaPago;
      this.estado = estado;
}
	    
	    public int getId() { return id; }
	    public void setId(int id) { this.id = id; }

	    public int getIdCliente() { return idCliente; }
	    public int getIdArtista() { return idArtista; }
	    public String getNombreCliente() { return nombreCliente; }
	    public String getTipoEvento() { return tipoEvento; }
	    public String getFecha() { return fecha; }
	    public String getMoneda() { return moneda; }
	    public double getTotal() { return total; }
	    public String getFormaPago() { return formaPago; }

	    public String getEstado() { return estado; }
	    public void setEstado(String estado) { this.estado = estado; }

	    @Override
	    public String resumen() {
	        return tipoEvento + " - " + fecha + " - " + nombreCliente;
	    }
	        private String nombreArtista;

	        public String getNombreArtista() { return nombreArtista; }
	        public void setNombreArtista(String nombreArtista) { this.nombreArtista = nombreArtista; 
	    }
	}    

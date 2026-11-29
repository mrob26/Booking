package modelo;

public class Artista extends Usuario implements Mostrable {
	 private String nombreArtistico;
	    private String tipoArtista;
	    private String genero;

	    public Artista(int id, String nombre, String correo, String clave, String telefono,
	                   String nombreArtistico, String tipoArtista, String genero) {
	        super(id, nombre, correo, clave, telefono);   
	        this.nombreArtistico = nombreArtistico;
	        this.tipoArtista = tipoArtista;
	        this.genero = genero;
	    }

	    public String getNombreArtistico() { return nombreArtistico; }
	    public void setNombreArtistico(String nombreArtistico) { this.nombreArtistico = nombreArtistico; }

	    public String getTipoArtista() { return tipoArtista; }
	    public void setTipoArtista(String tipoArtista) { this.tipoArtista = tipoArtista; }

	    public String getGenero() { return genero; }
	    public void setGenero(String genero) { this.genero = genero; }

	    @Override
	    public String resumen() {
	        return nombreArtistico + " - " + tipoArtista + " (" + genero + ")";
	    }

	    @Override
	    public String toString() {      
	        return resumen();
	    }
	}

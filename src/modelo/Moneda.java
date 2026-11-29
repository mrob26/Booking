package modelo;

public class Moneda {
	 public static final double TASA_USD = 60.0;
	    public static final double TASA_EUR = 65.0;

	    public static final String[] LISTA = {"DOP", "USD", "EUR"};
	    
	    public static double convertir(double montoDop, String moneda) {
	        if (moneda.equals("USD")) {
	            return redondear(montoDop / TASA_USD);
	        }
	        if (moneda.equals("EUR")) {
	            return redondear(montoDop / TASA_EUR);
	        }
	        return redondear(montoDop); 
}

	    public static double redondear(double valor) {
	        return Math.round(valor * 100) / 100.0;  
	    }
}
package practica;

public class Pregunta03GettersSetters {
	
	
	    private String nombre;
	    private double precio;
	    private int stock;

	    public void setPrecio(double precio) {
	        if (precio > 0) this.precio = precio;
	    }

	    public void setStock(int stock) {
	        if (stock >= 0) this.stock = stock;
	    }

		public String getNombre() {
			return nombre;
		}

		public void setNombre(String nombre) {
			this.nombre = nombre;
		}

	    /*
	     * CONCEPTO:
	     * Validar en el setter centraliza la lógica y evita repetir validaciones en cada uso.
	     */



}

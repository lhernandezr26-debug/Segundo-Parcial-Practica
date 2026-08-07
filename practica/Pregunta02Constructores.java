package practica;

public class Pregunta02Constructores {

	 private String codigo;
	    private String nombre;
	    private double precio;

	    public Pregunta02Constructores(String codigo, String nombre, double precio) {
	        this.setCodigo(codigo);
	        this.setNombre(nombre);
	        this.setPrecio(precio);
	    }

	    public Pregunta02Constructores() {
	        this("SIN-COD", "Sin nombre", 0.0);
	    }

		public String getCodigo() {
			return codigo;
		}

		public void setCodigo(String codigo) {
			this.codigo = codigo;
		}

		public String getNombre() {
			return nombre;
		}

		public void setNombre(String nombre) {
			this.nombre = nombre;
		}

		public double getPrecio() {
			return precio;
		}

		public void setPrecio(double precio) {
			this.precio = precio;
		}

	    /*
	     * CONCEPTO:
	     * El constructor vacío implícito lo agrega Java si no definimos ninguno.
	     * El constructor sin parámetros explícito lo escribimos nosotros y puede inicializar valores por defecto.
	     */
	}
	
	

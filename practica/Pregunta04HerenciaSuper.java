package practica;

public class Pregunta04HerenciaSuper {

	    static class Empleado {
	        protected String nombre;
	        protected double salarioBase;

	        public Empleado(String nombre, double salarioBase) {
	            this.nombre = nombre;
	            this.salarioBase = salarioBase;
	        }
	    }

	    static class Vendedor extends Empleado {
	        private double comision;

	        public Vendedor(String nombre, double salarioBase, double comision) {
	            super(nombre, salarioBase);
	            this.comision = comision;
	        }

	        public double salarioTotal() {
	            return salarioBase + comision;
	        }
	    }

	    /*
	     * CONCEPTO:
	     * super(nombre, salarioBase) inicializa la parte heredada.
	     * Debe ser la primera línea útil para que el objeto padre esté listo antes de la subclase.
	     */
	}


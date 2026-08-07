package practica;

public class Pregunta06Protected {
	

	    static class Contador {
	        protected int cuenta;
	        public Contador(int inicial) { this.cuenta = inicial; }
	        public int getCuenta() { return cuenta; }
	    }

	    static class ContadorHijo extends Contador {
	        public ContadorHijo(int inicial) { super(inicial); }
	        public void incrementarDesdeHijo(int delta) { cuenta += delta; }
	    }

	    /*
	     * CONCEPTO:
	     * protected permite acceso desde la misma clase, el mismo paquete y las subclases.
	     */
	}




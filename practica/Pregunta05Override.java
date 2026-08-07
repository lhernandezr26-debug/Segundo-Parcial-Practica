package practica;

public class Pregunta05Override {
	
	
	    static class Animal {
	        public void hacerSonido() {
	            System.out.println("Sonido genérico");
	        }
	    }

	    static class Perro extends Animal {
	        @Override
	        public void hacerSonido() {
	            System.out.println("¡Guau guau! El perro ladra.");
	        }
	    }

	    /*
	     * CONCEPTO:
	     * @Override asegura que realmente sobrescribimos un método existente.
	     * Si hay error de firma, el compilador lo detecta.
	     */
	}




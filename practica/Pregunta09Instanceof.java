package practica;

public class Pregunta09Instanceof {

	
	    static class Transporte {
	        protected String id;
	        public Transporte(String id) { this.id = id; }
	        public String getId() { return id; }
	    }

	    static class Avion extends Transporte {
	        private double altitudCrucero;
	        public Avion(String id, double altitudCrucero) {
	            super(id); this.altitudCrucero = altitudCrucero;
	        }
	        public double getAltitudCrucero() { return altitudCrucero; }
	    }

	    public static void describir(Transporte t) {
	        System.out.println("Id: " + t.getId());
	        if (t instanceof Avion) {
	            Avion a = (Avion) t;
	            System.out.println("Altitud de crucero: " + a.getAltitudCrucero());
	        }
	    }

	    /*
	     * CONCEPTO:
	     * instanceof se usa cuando necesitamos acceder a métodos específicos de una subclase
	     * que no existen en la superclase.
	     */
	}

	


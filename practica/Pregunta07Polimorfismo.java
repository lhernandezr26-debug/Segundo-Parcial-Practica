package practica;

public class Pregunta07Polimorfismo {
	
	
	    static abstract class Figura {
	        protected String color;
	        protected Figura(String color) { this.color = color; }
	        public abstract double area();
	        public String getColor() { return color; }
	    }

	    static class Rectangulo extends Figura {
	        private double base, altura;
	        public Rectangulo(String color, double base, double altura) {
	            super(color); this.base = base; this.altura = altura;
	        }
	        @Override public double area() { return base * altura; }
	    }

	    public static void imprimirEtiqueta(Figura f) {
	        System.out.println("Color: " + f.getColor());
	        System.out.println("Área: " + f.area());
	    }

	    public static void probar() {
	        Figura f = new Rectangulo("azul", 3, 4);
	        imprimirEtiqueta(f);
	    }

	    /*
	     * CONCEPTO:
	     * El método ejecutado depende del objeto real (Rectangulo), no del tipo de referencia (Figura).
	     */
	}




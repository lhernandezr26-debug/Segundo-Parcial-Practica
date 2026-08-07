package practica;

public class Pregunta10HerenciaSubclase {

	    static class Publicacion {
	        protected String titulo, isbn;
	        public Publicacion(String titulo, String isbn) {
	            this.titulo = titulo; this.isbn = isbn;
	        }
	    }

	    static class Revista extends Publicacion {
	        private int numeroEdicion;
	        public Revista(String titulo, String isbn, int numeroEdicion) {
	            super(titulo, isbn);
	            this.numeroEdicion = numeroEdicion;
	        }
	        public String fichaCorta() {
	            return "Revista: " + titulo + " | ISBN: " + isbn + " | Edición Nº: " + numeroEdicion;
	        }
	    }

	    /*
	     * CONCEPTO:
	     * Revista es una Publicacion, pero añade atributos y métodos propios.
	     * Reutiliza lo común y extiende con lo específico.
	     */
	}



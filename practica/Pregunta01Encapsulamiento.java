package practica;

public class Pregunta01Encapsulamiento {

	
	private int edad;

    public int getEdad() { return edad; }

    public void setEdad(int edad) {
        if (edad > 0) {
            this.edad = edad;
        }
    }

    /*
     * CONCEPTO:
     * Encapsular con private protege los atributos.
     * Validar en el setter asegura que siempre tengan valores correctos.
     */

}

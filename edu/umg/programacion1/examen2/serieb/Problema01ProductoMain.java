package edu.umg.programacion1.examen2.serieb;

public class Problema01ProductoMain {
    public static void main(String[] args) {
        Producto producto1 = new Producto("A1","Laptop",4500,5);
        Producto producto2 = new Producto("B2","Mouse",100,2);

        producto1.mostrarResumen();
        producto2.mostrarResumen();

        System.out.println("\nVenta de 3 laptops:");
        System.out.println("¿Éxito? " + producto1.vender(3));
        producto1.mostrarResumen();

        System.out.println("\nVenta de 5 mouses:");
        System.out.println("¿Éxito? " + producto2.vender(5));
        producto2.mostrarResumen();
    }
}

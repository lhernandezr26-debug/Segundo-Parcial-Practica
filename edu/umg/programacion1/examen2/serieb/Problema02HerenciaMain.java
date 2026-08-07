package edu.umg.programacion1.examen2.serieb;

public class Problema02HerenciaMain {
    public static void main(String[] args) {
        Empleado empleado = new Empleado("Ana", 3000);
        Vendedor vendedor = new Vendedor("Luis", 2500, 800);

        System.out.println(empleado.resumen());
        System.out.println(vendedor.resumen());
    }
}

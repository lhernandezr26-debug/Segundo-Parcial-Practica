package edu.umg.programacion1.examen2.serieb;

public class Problema04FiguraMain {
    public static void main(String[] args) {
        Figura[] figuras = {
            new Rectangulo("rojo", 3, 4),
            new Circulo("azul", 5)
        };

        for (Figura figura : figuras) {
            System.out.println("Figura color " + figura.getColor() +
                    " | Área: " + figura.area());
        }
    }
}

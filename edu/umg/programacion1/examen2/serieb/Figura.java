package edu.umg.programacion1.examen2.serieb;

abstract class Figura {
    protected String color;
    public Figura(String color) { this.color = color; }
    public abstract double area();
    public String getColor() { return color; }
}

class Rectangulo extends Figura {
    private double base, altura;
    public Rectangulo(String color, double base, double altura) {
        super(color); this.base = base; this.altura = altura;
    }
    @Override public double area() { return base * altura; }
}

class Circulo extends Figura {
    private double radio;
    public Circulo(String color, double radio) {
        super(color); this.radio = radio;
    }
    @Override public double area() { return Math.PI * radio * radio; }
}

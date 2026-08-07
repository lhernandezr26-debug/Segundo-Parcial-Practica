package edu.umg.programacion1.examen2.serieb;

class Empleado {
    protected String nombre;
    protected double salarioBase;

    public Empleado(String nombre, double salarioBase) {
        this.nombre = nombre;
        this.salarioBase = salarioBase;
    }

    public String resumen() {
        return "Empleado: " + nombre + " | Salario base: Q" + salarioBase;
    }
}

class Vendedor extends Empleado {
    private double comision;

    public Vendedor(String nombre, double salarioBase, double comision) {
        super(nombre, salarioBase);
        this.comision = comision;
    }

    @Override
    public String resumen() {
        return "Vendedor: " + nombre + " | Base: Q" + salarioBase +
                " | Comisión: Q" + comision +
                " | Total: Q" + (salarioBase + comision);
    }
}


package edu.umg.programacion1.examen2.serieb;

public class Producto {

		    private String codigo, nombre;
	    private double precio;
	    private int stock;
		public Object mostrarResumen;

	    public Producto(String codigo, String nombre, double precio, int stock) {
	        this.codigo = codigo;
	        this.nombre = nombre;
	        this.precio = (precio > 0) ? precio : 1.0;
	        this.stock = (stock >= 0) ? stock : 0;
	    }

	    public boolean vender(int n) {
	        if (n > 0 && stock >= n) { stock -= n; return true; }
	        return false;
	    }

	    public void mostrarResumen() {
	        System.out.println("Producto: " + codigo + " | " + nombre +
	                " | Precio: Q" + precio + " | Stock: " + stock);
	    }
	}

	
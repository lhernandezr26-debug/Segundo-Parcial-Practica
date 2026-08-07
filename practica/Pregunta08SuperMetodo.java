package practica;

public class Pregunta08SuperMetodo {

	
	    static class Cuenta {
	        protected double saldo;
	        public Cuenta(double saldoInicial) { this.saldo = saldoInicial; }
	        public void depositar(double monto) { if (monto > 0) saldo += monto; }
	        public double getSaldo() { return saldo; }
	    }

	    static class CuentaBonificada extends Cuenta {
	        public CuentaBonificada(double saldoInicial) { super(saldoInicial); }
	        @Override
	        public void depositar(double monto) {
	            if (monto > 0) {
	                saldo += 0.01 * monto;
	                super.depositar(monto);
	            }
	        }
	    }

	    /*
	     * CONCEPTO:
	     * depositar(monto) llamaría al mismo método sobrescrito → recursión.
	     * super.depositar(monto) invoca el método original de la superclase.
	     */
	}

	

package edu.umg.programacion1.examen2.serieb;

class Cuenta {
    protected double saldo;

    public Cuenta(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    public void depositar(double monto) {
        if (monto > 0) saldo += monto;
    }

    public double getSaldo() { return saldo; }
}

class CuentaAhorro extends Cuenta {
    public CuentaAhorro(double saldoInicial) {
        super(saldoInicial);
    }

    @Override
    public void depositar(double monto) {
        if (monto >= 100) {
            saldo += monto;
        } else {
            System.out.println("Depósito rechazado: mínimo Q100");
        }
    }
}


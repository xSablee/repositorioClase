package r6Ej2;

public class Cuenta {

	private double saldo;
	private int numReintegros;
	private int numIngresos;

	public Cuenta(double saldo) {
		if (saldo > 0) {

			this.saldo = saldo;
			this.numIngresos = 0;
			this.numReintegros = 0;
		} else {
			System.out.println(
					"Error, el saldo inicial no puede ser negativo. Se pondrá el valor del saldo a 0, si quieres añadir dinero. Dirígete al apartado hacer ingreso.");
			this.saldo = 0;
			this.numIngresos = 0;
			this.numReintegros = 0;
		}
	}

	public Cuenta() {
		this.saldo = 0;
		this.numIngresos = 0;
		this.numReintegros = 0;
	}

	public double getSaldo() {
		return saldo;
	}

	public int getNumReintegros() {
		return numReintegros;
	}

	public int getNumIngresos() {
		return numIngresos;
	}

	public String toString() {
		return "Saldo actual: " + saldo + " € | Ingresos realizados: " + numIngresos + " | Reintegros realizados: "
				+ numReintegros;
	}

	public void ingresarDinero(double cantidadAIngresar) {
		if (cantidadAIngresar > 0) {
			this.saldo += cantidadAIngresar;
			this.numIngresos++;
			System.out.println("Ingreso realizado correctamente.");
		} else {
			System.out.println("Error: La cantidad a ingresar debe ser mayor a 0.");
		}
	}

	public void sacarDinero(double cantidadASacar) {
		if (cantidadASacar > 0 && this.saldo >= cantidadASacar) {
			this.saldo -= cantidadASacar;
			this.numReintegros++;
			System.out.println("Reintegro realizado correctamente.");
		} else {
			System.out.println("Error: La cantidad a retirar debe ser mayor a 0 y menor o igual que el saldo ("
					+ this.saldo + " €).");
		}
	}
}

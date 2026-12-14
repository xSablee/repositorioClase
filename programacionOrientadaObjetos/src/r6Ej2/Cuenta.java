//2. Realizar un programa que permita gestionar el saldo de una cuenta corriente. Una vez introducido el
//saldo inicial, se mostrará un menú que permitirá efectuar las siguientes operaciones:
//1 Hacer un reintegro, se pedirá la cantidad a retirar.
//2 Hacer un ingreso, se pedirá la cantidad a ingresar.
//3 Consultar el saldo y el número de reintegros e ingresos realizados.
//4 Finalizar las operaciones. Debe confirmar si realmente desea salir e informar del saldo al final de
//todas las operaciones.
//Debe realizarse una clase Cuenta y la clase Principal.
package r6Ej2;

public class Cuenta {

	private double saldo;
	private int numReintegros;
	private int numIngresos;
	

	public Cuenta(double saldo) {
		super();
		try {
			if (saldo >= 0) {
				this.saldo = saldo;
				this.numIngresos = 0;
				this.numReintegros = 0;
			} else {
				throw new Exception();
			}
		} catch (Exception e) {
			String errorIngreso = "La cantidad ha ingresar debe ser mayor a 0";
			System.out.println(errorIngreso);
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
		return "Cuenta [saldo=" + saldo + ", numReintegros=" + numReintegros + ", numIngresos=" + numIngresos + "]";
	}

	public void ingresarDinero(double cantidadAIngresar) {
		try {
			if (cantidadAIngresar > 0) {
				this.saldo += cantidadAIngresar;
				this.numIngresos++;
			} else {
				throw new Exception();
			}
		} catch (Exception e) {
			String errorIngreso = "La cantidad ha ingresar debe ser mayor a 0";
			System.out.println(errorIngreso);
		}
		
	}

	public void sacarDinero(double cantidadASacar) {
		try {
			if (cantidadASacar > 0 && this.saldo > cantidadASacar) {
				this.saldo -= cantidadASacar;
				this.numReintegros++;
			} else {
				throw new Exception();
			}
		} catch (Exception e) {
			String errorRetirada = "La cantidad a retirar debe ser mayor a 0 y menor que el saldo";
			System.out.println(errorRetirada);
		}
	}

}

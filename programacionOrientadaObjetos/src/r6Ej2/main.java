//2. Realizar un programa que permita gestionar el saldo de una cuenta corriente. Una vez introducido el
//saldo inicial, se mostrará un menú que permitirá efectuar las siguientes operaciones:
//1 Hacer un reintegro, se pedirá la cantidad a retirar.
//2 Hacer un ingreso, se pedirá la cantidad a ingresar.
//3 Consultar el saldo y el número de reintegros e ingresos realizados.
//4 Finalizar las operaciones. Debe confirmar si realmente desea salir e informar del saldo al final de
//todas las operaciones.
//Debe realizarse una clase Cuenta y la clase Principal.
package r6Ej2;

import java.util.Scanner;

public class main {
	private static Scanner teclado = new Scanner(System.in);
	private static final String[] posiblesRespuestas = { "Si", "Sí", "si", "SI", "SÍ", "sí" };

	public static void main(String[] args) {
		
		solicitarSaldoInicial();
		menuGeneral(cuenta1);
	}

	private static void solicitarSaldoInicial() {
		String solicitarSaldoInicial = "¿Cuánto dinero desea ingresar?";
		
		System.out.println(solicitarSaldoInicial);
		Cuenta cuenta1 = new Cuenta(Double.parseDouble(teclado.nextLine()));
	}

	private static void menuGeneral(Cuenta cuenta1) {
		String preguntarAccion = "¿Que acción desea realizar?" + "\n1.Ingreso" + "\n2.Reintegro"
				+ "\n3.Mirar número de ingresos" + "\n4.Mirar número de reintegros"
				+ "\n (Escriba 1,2,3 o 4 para la acción que desee realizar)";
		int reintegroOReingreso;
		do {
			do {
				System.out.println(preguntarAccion);
				reintegroOReingreso = Integer.parseInt(teclado.nextLine());
			} while (reintegroOReingreso != 1 && reintegroOReingreso != 2 && reintegroOReingreso != 3
					&& reintegroOReingreso != 4);

			switch (reintegroOReingreso) {
			case 1:
				menuIngresos();
				break;
			case 2:
				menuReintegros();
				break;
			case 3:
				cuenta1.getNumIngresos();
				break;
			case 4:
				cuenta1.getNumReintegros();
				break;
			default:
				break;
			}
			continuarOperaciones();
		} while (condition);
		
	}

	private static void menuReintegros() {
		String preguntarCantidadARetirar = "¿Qué cantidad desea retirar?";
		double cantidadRetirar;

		System.out.println(preguntarCantidadARetirar);
		cantidadRetirar = Double.parseDouble(teclado.nextLine());

		cuenta1.sacarDinero(cantidadRetirar);
	}

	private static void menuIngresos() {
		String preguntarCantidadAIngresar = "¿Qué cantidad desea ingresar";
		double cantidadIngresar;
		
		System.out.println(preguntarCantidadAIngresar);
		cantidadIngresar = Double.parseDouble(teclado.nextLine());
		
		cuenta1.
		
	}

	private static boolean continuarOperaciones() {
		String stFinalizarOperacion;
		String salidaFinalizarOperacion = "¿Desea salir?";
		boolean finalizarOperacion = false;

		do {
			System.out.println(salidaFinalizarOperacion);
			stFinalizarOperacion = teclado.nextLine();
			for (int i = 0; i < posiblesRespuestas.length && !finalizarOperacion; i++) {
				if (stFinalizarOperacion.equals(posiblesRespuestas[i])) {
					finalizarOperacion = true;
				}
			}
		} while (!finalizarOperacion);

	}

}

package r6Ej2;

import java.util.Scanner;

public class main {
	private static Scanner teclado = new Scanner(System.in);

	public static void main(String[] args) {
		Cuenta cuenta1 = solicitarSaldoInicial();
		menuGeneral(cuenta1);
	}

	private static Cuenta solicitarSaldoInicial() {
		double saldoInicial;
		
		System.out.println("Introduzca el saldo inicial de la cuenta:");
		saldoInicial = Double.parseDouble(teclado.nextLine());
		return new Cuenta(saldoInicial);
	}

	private static void menuGeneral(Cuenta cuenta1) {
		String preguntarAccion = "\n¿Qué acción desea realizar?" + "\n1. Hacer un reintegro" + "\n2. Hacer un ingreso"
				+ "\n3. Consultar saldo, ingresos y reintegros" + "\n4. Finalizar operaciones"
				+ "\n(Escriba 1, 2, 3 o 4):";

		int opcion;
		boolean salir = false;

		do {
			System.out.println(preguntarAccion);
			opcion = Integer.parseInt(teclado.nextLine());

			switch (opcion) {
			case 1:
				menuReintegros(cuenta1);
				break;
			case 2:
				menuIngresos(cuenta1);
				break;
			case 3:
				System.out.println(cuenta1.toString());
				break;
			case 4:
				salir = confirmarSalida();
				break;
			default:
				System.out.println("Opción no válida. Por favor, elija entre 1 y 4.");
				break;
			}
		} while (!salir);

		System.out.println("Operaciones finalizadas. Saldo final de la cuenta: " + cuenta1.getSaldo() + " €");
	}

	private static void menuReintegros(Cuenta cuenta1) {
		System.out.println("¿Qué cantidad desea retirar?");
		double cantidadRetirar = Double.parseDouble(teclado.nextLine());
		cuenta1.sacarDinero(cantidadRetirar);
	}

	private static void menuIngresos(Cuenta cuenta1) {
		System.out.println("¿Qué cantidad desea ingresar?");
		double cantidadIngresar = Double.parseDouble(teclado.nextLine());
		cuenta1.ingresarDinero(cantidadIngresar);
	}

	private static boolean confirmarSalida() {
		System.out.println("¿Realmente desea salir? (S/N)");
		String respuesta = teclado.nextLine().trim();
		return respuesta.equalsIgnoreCase("si") || respuesta.equalsIgnoreCase("sí") || respuesta.equalsIgnoreCase("s");
	}
}

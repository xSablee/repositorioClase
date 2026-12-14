//Realizar un programa que simule el cambio de contraseña de un usuario. Solicitará la contraseña anterior y la actual. 
//Si el número de caracteres que tienen en común la contraseña anterior y la actual (caracteres iguales y en la misma posición) 
//es mayor a 4 no se dará por válida. También debe comprobarse que la nueva contraseña tenga al menos 8 caracteres y no contenga
//el espacio.
//
//Se informará si la nueva contraseña es o no correcta, según los ejemplos de ejecución indicados. Se valorará la estructura modular
//del programa.
//
//Introduce contraseña anterior:holacaracola
//Introduce nueva contraseña: hoxxcar000
//La nueva contraseña no es válida, se parece demasiado a la anterior
//
//Introduce contraseña anterior:holacaracola
//Introduce nueva contraseña: hox
//La nueva contraseña no es válida, no tiene los 8 caracteres mínimos o contiene espacios.
//
//Introduce contraseña anterior:holacaracola
//Introduce nueva contraseña: hoxxdoli
//Nueva contraseña correcta.
package examenesArraysString;

import java.util.Scanner;

public class EX1EJ3 {
	private static final int MAXIMO_SIMILITUDES = 4;
	private static Scanner teclado = new Scanner(System.in);

	public static void main(String[] args) {
		String contraseñaAntigua, contraseñaNueva;
		boolean siSePareceAAnterior, contraseñaValida = false;

		System.out.println("Introduce tu contraseña anterior: ");
		contraseñaAntigua = teclado.nextLine();
		System.out.println("Introduce tu nueva contraseña: ");
		contraseñaNueva = teclado.nextLine();

		siSePareceAAnterior = comprobarQueNoSeParezcaAAnterior(contraseñaAntigua, contraseñaNueva);
		if (!siSePareceAAnterior) {
			contraseñaValida = validacionContraseñaNueva(contraseñaNueva);
		}
		if (contraseñaValida) {
			System.out.println("Contraseña correcta");
		}
	}

	private static boolean validacionContraseñaNueva(String contraseñaNueva) {
		boolean contraseñaValida = true;
		
		if (contraseñaNueva.length() < 8 || (contraseñaNueva.contains(" "))) {
			contraseñaValida = false;
			System.out.println("La nueva contraseña no es válida, no tiene los 8 caracteres mínimos o contiene espacios");
		}
		
		return contraseñaValida;
	}

	private static boolean comprobarQueNoSeParezcaAAnterior(String contraseñaAntigua, String contraseñaNueva) {
		int contadorSimilitudes = 0;
		String contraseñaMasLarga, contraseñaMasCorta;
		boolean siSePareceAAnterior = false;

		if (contraseñaAntigua.length() > contraseñaNueva.length()) { // se hace esto para que no haya un error de
																		// indexOutOfBonds
			contraseñaMasLarga = contraseñaAntigua;
			contraseñaMasCorta = contraseñaNueva;
		} else {
			contraseñaMasLarga = contraseñaNueva;
			contraseñaMasCorta = contraseñaAntigua;
		}

		for (int i = 0; i < contraseñaMasCorta.length() && contadorSimilitudes < MAXIMO_SIMILITUDES; i++) {
			if (contraseñaMasLarga.charAt(i) == contraseñaMasCorta.charAt(i)) {
				contadorSimilitudes++;
			}
		}

		if (contadorSimilitudes == MAXIMO_SIMILITUDES) {
			System.out.println("La nueva contraseña no es válida, se parece demasiado a la anterior");
			siSePareceAAnterior = true;
		}

		return siSePareceAAnterior;
	}

}

//Un método que devuelve una cadena con el primer número completo que contiene una cadena de texto.
//Si no hay ningún número devuelve la cadena vacía. Puedes suponer que la frase y los números contenidos en ella son correctos.
//Consejo: Utiliza split
//public static String primerNumero ( String cadena)Ejemplos:
//Entrada: Tengo 25 años y tu 22 -> Devuelve "25"
//Entrada: Esto ocurrió en 1992, como la Expo -> Devuelve "1992"
//Entrada: No sé su edad -> Devuelve la cadena vacía ""   

package examenesArraysString;

import java.util.Iterator;
import java.util.Scanner;

public class EX1EJ5 {
	private static Scanner teclado = new Scanner(System.in);

	public static void main(String[] args) {
		String cadena;
		String cadenaDeNumeros;
		
		System.out.println("Introduzca frase: ");
		cadena = teclado.nextLine();
		
		cadenaDeNumeros = devolverNumeroDeCadena(cadena);
		System.out.println("La cadena resultante es: \n" + cadenaDeNumeros);
	}

	private static String devolverNumeroDeCadena(String cadena) {
		boolean tieneNumero = false;
		int i;
		String[] cadenasSeparadasPorEspacios = cadena.split(" ");
		StringBuilder sbcadenaDeNumeros = new StringBuilder("");
		
		for ( i = 0; i < cadenasSeparadasPorEspacios.length && !tieneNumero; i++) {
			if (Character.isDigit(cadenasSeparadasPorEspacios[i].charAt(0))) {
				tieneNumero = true;
			}
		}
		if (tieneNumero) {
			for (int j = 0; j < cadenasSeparadasPorEspacios[i-1].length(); j++) {
				if (Character.isDigit(cadenasSeparadasPorEspacios[i-1].charAt(j))) {
					sbcadenaDeNumeros.append(cadenasSeparadasPorEspacios[i-1].charAt(j));
				}
			}
		}
		return sbcadenaDeNumeros.toString();
	}

}

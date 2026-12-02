//Diseñar un programa que determine la cantidad de vocales diferentes,
//que tiene una palabra o frase introducida por teclado. Por ejemplo, la
//cadena “Abaco”, devolvería 2.

package relacion6String;

import java.util.Scanner;

public class EJ7 {
	private static Scanner teclado = new Scanner(System.in);

	public static void main(String[] args) {
		String frase;
		int numeroDeVocalesDistinas;

		frase = solicitarFrase();
		numeroDeVocalesDistinas = calcularVocales(frase);

		System.out.println("Tiene un total de " + numeroDeVocalesDistinas + " vocales distintas");
	}

	private static int calcularVocales(String frase) {
		int numeroDeVocalesDistinas = 0;
		String vocales = new String("AEIOUÁÉÍÓÚ");
		for (int i = 0; i < vocales.length() / 2; i++) {
			if ((frase.toUpperCase().contains(vocales.substring(i, i + 1))) || (frase.toUpperCase()
					.contains(vocales.substring((i + vocales.indexOf("Á")), (i + vocales.indexOf("Á")) + 1)))) {
				numeroDeVocalesDistinas++;
			}
		}
		return numeroDeVocalesDistinas;
	}

	private static String solicitarFrase() {
		String frase;

		System.out.println("Introduzca frase:");
		frase = teclado.nextLine();

		return frase;
	}

}

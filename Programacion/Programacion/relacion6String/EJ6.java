//6. Realizar un programa que reemplace una palabra por otra en un texto.
//Introduce un texto original: El lenguaje Java es un lenguaje de alto nivel
//Introduce el texto a buscar: lenguaje
//Introduce el texto a reemplazar: lenguaje de programación
//El texto modificado es:
//El lenguaje de programación Java es un lenguaje de programación de alto nivel
//IMPORTANTE: No puede usarse el método replaceAll

package relacion6String;

import java.util.Scanner;

public class EJ6 {
	private static Scanner teclado = new Scanner(System.in);

	public static void main(String[] args) {
		String textoOriginal, textoABuscar, textoAReemplazar, textoModificado;

		do {
			System.out.println("Introduce un texto orignal:");
			textoOriginal = teclado.nextLine();

			System.out.println("Introduce el texto a buscar:");
			textoABuscar = teclado.nextLine();
		} while (!textoOriginal.contains(textoABuscar));

		System.out.println("Introduce el texto a reemplazar:");
		textoAReemplazar = teclado.nextLine();

		textoModificado = modificadorDeTexto(textoOriginal, textoABuscar, textoAReemplazar);

		System.out.println("El nuevo texto modificado es: " + textoModificado);
	}

	private static String modificadorDeTexto(String textoOriginal, String textoABuscar, String textoAReemplazar) {
		StringBuilder sbTextoModificado = new StringBuilder(textoOriginal);
		int posicionPalabraEnElTexto = 0;

		do {
			posicionPalabraEnElTexto = sbTextoModificado.indexOf(textoABuscar, (posicionPalabraEnElTexto));
			if (posicionPalabraEnElTexto != -1) {
				sbTextoModificado = sbTextoModificado.delete(posicionPalabraEnElTexto,
						(textoABuscar.length() + posicionPalabraEnElTexto));
				sbTextoModificado = sbTextoModificado.insert(posicionPalabraEnElTexto, textoAReemplazar);
				posicionPalabraEnElTexto += textoAReemplazar.length();
			}
		} while (posicionPalabraEnElTexto != -1);

		return sbTextoModificado.toString();
	}

}

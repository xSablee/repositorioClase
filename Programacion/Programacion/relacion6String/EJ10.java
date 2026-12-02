//10. Realizar un programa que solicite 10 direcciones webs y para cada una de ellas informe si es o no
//válida. Las direcciones válidas deben tener el formato:
//http:// www.direccion.com
//ó
//http://www.direccion.es
//Donde dirección puede contener letras o números, al menos 1, la primera una letra.
//Ejemplo direcciones válidas:
//http://www.elmundo.es
//http://www.a.com
//http://www.marca2.com
//Ejemplo direcciones inválidas
//http://www.2a.es
//http://www.el mundo.es
//http://www.com
//h://www.elmundo.es

package relacion6String;

import java.util.Scanner;

public class EJ10 {
	private static Scanner teclado = new Scanner(System.in);

	public static void main(String[] args) {
		String[] urls = new String[10];
		boolean urlsCorrectas;
		boolean [] separacionesCorrectas = new boolean[urls.length];

		urlsCorrectas = false;
		solicitarPaginasWeb(urls);
		urlsCorrectas = validacionDeSeparacionesPorPuntos(urls, separacionesCorrectas);
	}

	private static boolean validacionDeSeparacionesPorPuntos(String[] urls, boolean[] separacionesCorrectas) {
		boolean validacionDeSeparacionesPorPuntos = true;
		String[] sbSeparacionesUrl = null;

		for (int i = 0; i < urls.length; i++) { // comprobamos que tiene 2 puntos
			sbSeparacionesUrl = urls[i].split("\\.", -1);
			if (sbSeparacionesUrl.length != 3) {
				System.out.println("La direccion url " + (i + 1) + " es errónea, tiene más de 2 puntos");
				validacionDeSeparacionesPorPuntos = false;
				separacionesCorrectas[i] = false;
			} else {
				separacionesCorrectas[i] = true;
			}
		}
		return validacionDeSeparacionesPorPuntos;
	}

	private static void solicitarPaginasWeb(String[] urls) {
		for (int i = 0; i < urls.length; i++) {
			System.out.println("Introduzca url " + (i + 1) + " de " + 10);
			urls[i] = teclado.nextLine();
		}
	}
}

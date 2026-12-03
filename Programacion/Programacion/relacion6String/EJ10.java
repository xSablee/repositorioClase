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
	private static final String PROTOCOLO = "http://www";
	private static Scanner teclado = new Scanner(System.in);

	public static void main(String[] args) {
		String[] urls = new String[10];
		boolean[] booleanUrls = new boolean[10];
		boolean puntosCorrectos, formatoCorrectoComienzo, formatoDireccionCorrecto, formatoFinalCorrecto;

		for (int i = 0; i < urls.length; i++) {
			formatoCorrectoComienzo = false;
			formatoDireccionCorrecto = false;
			formatoFinalCorrecto = false;
			solicitarUrls(urls, i);
			puntosCorrectos = validacionDeLosPuntos(urls, i);
			if (puntosCorrectos) {
				formatoCorrectoComienzo = validacionComienzoUrl(urls, i);
				if (!formatoCorrectoComienzo) {
					System.out.println("Error en el cominezo de url, debería ser http://www");
				}
				formatoDireccionCorrecto = validacionDireccionUrl(urls, i);
				if (!formatoDireccionCorrecto) {
					System.out.println(
							"Error en la dirección de Url, debe empezar por una letra y contener únicamente letras y números");
				}
				formatoFinalCorrecto = validacionFinalUrl(urls, i); // vamos a poner que tenga que tener 2 a 3 de
																	// longitud y que sean solo letras
				if (!formatoFinalCorrecto) {
					System.out.println("Error en el final de la url");
				}
			} else {
				System.out.println("Error, la url debe tener 2 '.'");
			}
			if (puntosCorrectos && formatoFinalCorrecto && formatoCorrectoComienzo && formatoDireccionCorrecto) {
				booleanUrls[i] = true;
			} else {
				booleanUrls[i] = false;
			}
		}
		metodoParaMostrarElTotalDeUrlsCorrectasEIncorrectas(urls, booleanUrls);
	}

	private static void metodoParaMostrarElTotalDeUrlsCorrectasEIncorrectas(String[] urls, boolean[] booleanUrls) {
		StringBuilder salidasCorrectas = new StringBuilder("Las siguientes salidas son correctas:");
		StringBuilder salidasIncorrectas = new StringBuilder("Las siguientes salidas son incorrectas:");

		for (int i = 0; i < booleanUrls.length; i++) {
			if (booleanUrls[i]) {
				salidasCorrectas.append("\n→ " + urls[i]);
			} else {
				salidasIncorrectas.append("\n→ " + urls[i]);
			}
		}
		System.out.println();
		System.out.print("\n" + salidasCorrectas.toString());
		System.out.println();
		System.out.print("\n" + salidasIncorrectas.toString());
	}

	private static boolean validacionFinalUrl(String[] urls, int i) {
		boolean formatoFinalCorrecto = true;
		String finalUrl = new String(urls[i].substring(urls[i].lastIndexOf(".") + 1));

		if (finalUrl.length() != 2 && finalUrl.length() != 3) {
			formatoFinalCorrecto = false;
		} else {
			for (int j = 0; j < finalUrl.length() && formatoFinalCorrecto; j++) {
				if (!Character.isLetter(finalUrl.charAt(j))) {
					formatoFinalCorrecto = false;
				}
			}
		}

		return formatoFinalCorrecto;
	}

	private static boolean validacionDireccionUrl(String[] urls, int i) {
		boolean formatoDireccionCorrecto = true;
		String direccionUrl = new String(urls[i].substring((urls[i].indexOf(".") + 1), (urls[i].lastIndexOf("."))));

		if (direccionUrl.length() == 0 || (!Character.isLetter(direccionUrl.charAt(0)))) {
			formatoDireccionCorrecto = false;
		} else {
			if (direccionUrl.length() == 1) {
			} else {
				for (int j = 1; j < direccionUrl.length() && formatoDireccionCorrecto; j++) {
					if ((!Character.isLetter(direccionUrl.charAt(j))) && (!Character.isDigit(direccionUrl.charAt(j)))) {
						formatoDireccionCorrecto = false;
					}
				}
			}
		}

		return formatoDireccionCorrecto;
	}

	private static boolean validacionComienzoUrl(String[] urls, int i) {
		boolean formatoCorrectoComienzo = true;
		String cominezoUrl = new String(urls[i].substring(0, (urls[i].indexOf("."))));

		if (!cominezoUrl.equals(PROTOCOLO)) {
			formatoCorrectoComienzo = false;
		}

		return formatoCorrectoComienzo;
	}

	private static boolean validacionDeLosPuntos(String[] urls, int i) {
		String[] urlAValidar = urls[i].split("\\.", -1);
		boolean puntosCorrectos = true;

		if (urlAValidar.length != 3) {
			puntosCorrectos = false;
		}

		return puntosCorrectos;
	}

	private static void solicitarUrls(String[] urls, int i) {
		System.out.println("Introduzca url " + (i + 1) + " de " + 10);
		urls[i] = teclado.nextLine();
	}

}

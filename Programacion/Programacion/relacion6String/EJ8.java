//8. Crear un método que, tomando una cadena de texto como entrada,
//construya y devuelva otra cadena formada de la siguiente manera: el
//método debe colocar todas las consonantes al principio y todas las
//vocales al final de la misma, eliminando los blancos.
//Por ejemplo, pasándole la cadena "curso de programacion", una posible
//solución sería "crsdprgrmcnuoeoaaio".

package relacion6String;

import java.util.Scanner;

public class EJ8 {
	private static Scanner teclado = new Scanner(System.in);

	public static void main(String[] args) {
		String cadenaAModificar = "", cadenaModificada;
		boolean tieneSoloConsonantesYVocales = true;

		do {
			System.out.println("Introduce frase:");
			cadenaAModificar = teclado.nextLine();

			for (int i = 0; i < cadenaAModificar.length() && tieneSoloConsonantesYVocales; i++) {
				if (!(Character.isLetter(cadenaAModificar.charAt(i)) || cadenaAModificar.charAt(i) == ' ')) {
					tieneSoloConsonantesYVocales = false;
				}
			}
		} while (!tieneSoloConsonantesYVocales);

		cadenaModificada = metodoTranscriptorDeFrase(cadenaAModificar);

		System.out.println("El string o frase modificada es: " + cadenaModificada);
	}

	private static String metodoTranscriptorDeFrase(String cadenaAModificar) {
		boolean[] siVocalArray = null;
		String cadenaModificada = "";

		cadenaAModificar = cadenaAModificar.replace(" ", "");
		cadenaAModificar = cadenaAModificar.toUpperCase();
		siVocalArray = new boolean[cadenaAModificar.length()];

		for (int i = 0; i < cadenaAModificar.length(); i++) {
			if (cadenaAModificar.charAt(i) == 'A' || cadenaAModificar.charAt(i) == 'E'
					|| cadenaAModificar.charAt(i) == 'I' || cadenaAModificar.charAt(i) == 'O'
					|| cadenaAModificar.charAt(i) == 'U') {
				siVocalArray[i] = true;
			} else {
				siVocalArray[i] = false;
			}
		}

		for (int i = 0; i < siVocalArray.length; i++) {
			if (!siVocalArray[i]) {
				cadenaModificada += cadenaAModificar.charAt(i);
			}
		}

		for (int i = 0; i < siVocalArray.length; i++) {
			if (siVocalArray[i]) {
				cadenaModificada += cadenaAModificar.charAt(i);
			}
		}

		return cadenaModificada;
	}

}

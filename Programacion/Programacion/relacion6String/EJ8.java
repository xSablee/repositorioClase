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
		boolean tieneSoloConsonantesYVocalesYEspacios = true;

		do {
			System.out.println("Introduce frase:");
			cadenaAModificar = teclado.nextLine();

			for (int i = 0; i < cadenaAModificar.length() && tieneSoloConsonantesYVocalesYEspacios; i++) {
				if (!(Character.isLetter(cadenaAModificar.charAt(i)) || cadenaAModificar.charAt(i) == ' ')) {
					tieneSoloConsonantesYVocalesYEspacios = false;
				}
			}
		} while (!tieneSoloConsonantesYVocalesYEspacios || cadenaAModificar.equals(""));

		cadenaModificada = metodoTranscriptorDeFrase(cadenaAModificar);

		System.out.println("El string o frase modificada es: " + cadenaModificada.toLowerCase());
	}

	private static String metodoTranscriptorDeFrase(String cadenaAModificar) {
		boolean[] siVocalArray = null;
		String cadenaModificada = "", vocales = "AEIOU";
		// StringBuilder cadenaModificadaSB;

		cadenaAModificar = cadenaAModificar.replace(" ", "");
		cadenaAModificar = cadenaAModificar.toUpperCase();
		siVocalArray = new boolean[cadenaAModificar.length()];

		for (int i = 0; i < cadenaAModificar.length(); i++) {
			if (cadenaAModificar.charAt(i) == vocales.charAt(0) || cadenaAModificar.charAt(i) == vocales.charAt(1)
					|| cadenaAModificar.charAt(i) == vocales.charAt(2) || cadenaAModificar.charAt(i) == vocales.charAt(3)
					|| cadenaAModificar.charAt(i) == vocales.charAt(4)) {
				siVocalArray[i] = true;
			} else {
				siVocalArray[i] = false;
			}
		}

		for (int i = 0; i < siVocalArray.length; i++) {
			if (!siVocalArray[i]) {
				cadenaModificada += cadenaAModificar.charAt(i);
				//cadenaModificadaSB.append(cadenaAmodificar.chartAt(i);
			}
		}

		for (int i = 0; i < siVocalArray.length; i++) {
			if (siVocalArray[i]) {
				cadenaModificada += cadenaAModificar.charAt(i);
				//cadenaModificadaSB.append(cadenaAmodificar.chartAt(i);
			}
		}
		//cadenaModificada = cadenaModificadaSB.toString;
		return cadenaModificada;
	}

}

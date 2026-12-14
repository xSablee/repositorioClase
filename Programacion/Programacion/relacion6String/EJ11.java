//11. Escribir un programa para jugar al ahorcado. El usuario deberá ir introduciendo letras y el programa
//deberá ir mostrando la palabra si la letra está, o bien, anotando fallos si son incorrectas. El programa
//acaba si se adivina la palabra o si se produce un total de 7 fallos.
//Nota: Para empezar utilizaremos una única palabra secreta aunque mejoraremos el programa en el
//siguiente tema para seleccionar una palabra aleatoriamente de entre un conjunto de palabras.

package relacion6String;

import java.util.Random;
import java.util.Scanner;

public class EJ11 {
	private static Scanner teclado = new Scanner(System.in);
	private static final int NUMERO_MAXIMO_DE_FALLOS = 7;

	public static void main(String[] args) {
		String palabraSecreta;
		String[] listadoDePalabrasPosibles = { "perro", "gato", "casa", "arbol", "libro", "mesa", "silla", "ventana",
				"puerta", "coche", "avion", "barco", "tren", "bicicleta", "reloj", "telefono", "ordenador", "pantalla",
				"teclado", "raton", "camisa", "pantalon", "zapato", "sombrero", "chaqueta", "manzana", "platano",
				"naranja", "fresa", "sandia", "tomate", "lechuga", "patata", "zanahoria", "cebolla", "agua", "leche",
				"cafe", "pan", "queso", "guitarra", "piano", "tambor", "flauta", "violin", "futbol", "baloncesto",
				"tenis", "natacion", "ciclismo", "montaña", "playa", "rio", "bosque", "desierto", "luna", "estrella",
				"planeta", "nube", "lluvia", "invierno", "verano", "primavera", "otono", "fuego", "escuela", "hospital",
				"biblioteca", "museo", "parque", "medico", "profesor", "bombero", "policia", "cocinero", "alegria",
				"tristeza", "miedo", "sorpresa", "calma", "amigo", "familia", "hermano", "abuelo", "vecino", "ciudad",
				"pueblo", "puente", "carretera", "edificio", "espejo", "llave", "moneda", "mochila", "paraguas",
				"tijeras", "martillo", "pincel", "lampara", "almohada" };
		String intento;
		int fallos = 0;
		boolean palabraAcertada = false;
		boolean hayFallo;
		StringBuilder visualizacionPalabraSecretaUsuario = new StringBuilder();

		palabraSecreta = escogerPalabraSecreta(listadoDePalabrasPosibles).toUpperCase();
		for (int i = 0; i < palabraSecreta.length(); i++) {
			visualizacionPalabraSecretaUsuario.append('_');
		}
		System.out.println(visualizacionPalabraSecretaUsuario);

		do {
			intento = entradaUsuario(palabraSecreta, fallos);
			hayFallo = validarSiIntentoEstaEnPalabraSecreta(intento, palabraSecreta,
					visualizacionPalabraSecretaUsuario);
			if (hayFallo) {
				fallos++;
			}
			System.out.println(visualizacionPalabraSecretaUsuario);
			palabraAcertada = visualizacionPalabraSecretaUsuario.toString().equals(palabraSecreta);
		} while (fallos < NUMERO_MAXIMO_DE_FALLOS && !palabraAcertada);
	}

	private static boolean validarSiIntentoEstaEnPalabraSecreta(String intento, String palabraSecreta,
			StringBuilder visualizacionPalabraSecretaUsuario) {
		int posicion = palabraSecreta.indexOf(intento);
		if (posicion == -1) {
			return true;
		}

		for (int i = posicion; i < palabraSecreta.length(); i = palabraSecreta.indexOf(intento, i + 1)) {
			if (i != -1) {
				visualizacionPalabraSecretaUsuario.setCharAt(i, intento.charAt(0));
			}
		}
		return false;
	}

	private static String entradaUsuario(String palabraSecreta, int fallos) {
		String intento;

		do {
			System.out.println("Introduzca letra o vocal, este es su intento número " + (fallos + 1) + " de "
					+ NUMERO_MAXIMO_DE_FALLOS);
			intento = teclado.nextLine().toUpperCase();
		} while (intento.length() != 1 || !Character.isLetter(intento.charAt(0)));

		return intento;
	}

	private static String escogerPalabraSecreta(String[] listadoDePalabrasPosibles) {
		String palabraSecreta;
		Random posicionRandom = new Random();

		palabraSecreta = listadoDePalabrasPosibles[posicionRandom.nextInt(listadoDePalabrasPosibles.length)];

		return palabraSecreta;
	}

}

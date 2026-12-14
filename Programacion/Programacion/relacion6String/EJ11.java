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
		String letraIntento;
		StringBuilder letrasVocalesYaIntroducidas = new StringBuilder();
		boolean palabraAdivinada = false;
		int i = 0;

		palabraSecreta = escogerPalabraSecreta(listadoDePalabrasPosibles).toUpperCase();
		do {
			letraIntento = entradaUsuario(palabraSecreta);
			if (palabraSecreta.indexOf(letraIntento) != -1) {
				letrasVocalesYaIntroducidas.append(letraIntento);
			} else if (letrasVocalesYaIntroducidas.indexOf(letraIntento) != 1) {
				System.out.println("Letra o vocal previamente inroducida");
			} else {
				System.out.println("Letra o vocal correcta");
			}
		} while (i < 7 && palabraAdivinada);

	}

	private static String entradaUsuario(String palabraSecreta, int i) {
		String intento;

		do {
			System.out.println("Introduzca letra o vocal, este es su intento número " + (i + 1) + " de "
					+ NUMERO_MAXIMO_DE_FALLOS);
			intento = teclado.nextLine().toUpperCase();
		} while (intento.length() == 1 && Character.isLetter(intento.charAt(0)));

		return intento;
	}

	private static String escogerPalabraSecreta(String[] listadoDePalabrasPosibles) {
		String palabraSecreta;
		Random posicionRandom = new Random();

		palabraSecreta = listadoDePalabrasPosibles[posicionRandom.nextInt(listadoDePalabrasPosibles.length)];

		return palabraSecreta;
	}

}

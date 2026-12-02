//9. Realizar un programa para validar una dirección de correo.La dirección de correo tiene el
//formatousuario@organizacion.fin
//El usuario está formado por letras, números o el carácter punto. Su longitud es 1 o más y comienza
//siempre por una letra
//La organización está formada por letras y números. Su longitud es 1 o más y comienza por una letra
//El fin está formado solo por letras y tiene longitud 2 o 3.
package relacion6String;

import java.util.Scanner;

public class EJ9 {
	private static Scanner teclado = new Scanner(System.in);

	public static void main(String[] args) {
		String correo;
		boolean usuarioCorrecto, dominioCorrecto = false, finalCorrecto = false;

		do {
			usuarioCorrecto = false;
			dominioCorrecto = false;
			finalCorrecto = false;
			correo = solicitarCoreo();
			usuarioCorrecto = validacionDeCorreo(correo);

			if (usuarioCorrecto) {
				dominioCorrecto = validacionDeDominio(correo);
			}
			if (dominioCorrecto && usuarioCorrecto) {
				finalCorrecto = validacionDeFinal(correo);
			}
		} while ((!finalCorrecto) || (!usuarioCorrecto) || (!dominioCorrecto));

		System.out.println("Parámetros de validación de correo correcto");
	}

	private static boolean validacionDeFinal(String correo) {
		boolean finalCorrecto = true;
		StringBuilder finalCorreo;

		finalCorreo = new StringBuilder(correo.substring((correo.lastIndexOf((".")) + 1)));

		if (finalCorreo.length() != 2 && finalCorreo.length() != 3) {
			System.out.println("Error, el final del correo debe de tener 2-3 caracteres de longitud");
			finalCorrecto = false;
		} else {
			for (int i = 0; i < finalCorreo.length() && finalCorrecto; i++) {
				if (Character.isLetter(finalCorreo.charAt(i)) == true) {
				} else {
					finalCorrecto = false;
				}
			}
		}

		return finalCorrecto;
	}

	private static boolean validacionDeDominio(String correo) {
		boolean dominioCorrecto = true;
		StringBuilder dominioCorreo;

		if (correo.lastIndexOf(".") == -1 || correo.lastIndexOf(".") < correo.indexOf("@")) {
			System.out.println(
					"El domino debe de ser de más de una longitud y debe de tener el caracter '.' para separar con el final");
			dominioCorrecto = false;
		} else {
			dominioCorreo = new StringBuilder(correo.substring((correo.indexOf("@") + 1), correo.lastIndexOf(".")));
			if (dominioCorreo.length() < 1) {
				dominioCorrecto = false;
			} else {
				if (Character.isLetter(dominioCorreo.charAt(0)) == false) {
					System.out.println(
							"Error, el dominio debe de empezar por una letra y tener más de 1 caracter de longitud");
					dominioCorrecto = false;
				} else {
					for (int i = 1; i < dominioCorreo.length() && dominioCorrecto; i++) {
						if (Character.isLetter(dominioCorreo.charAt(i)) == true
								|| Character.isDigit(dominioCorreo.charAt(i)) == true) {
						} else {
							dominioCorrecto = false;
						}
					}
				}
			}
		}
		return dominioCorrecto;
	}

	private static boolean validacionDeCorreo(String correo) {
		StringBuilder usuarioCorreo;
		boolean parametrosCorrectos = true;

		if (correo.indexOf("@") == -1) {
			System.out.println("Por favor, introduzca el caracter '@'.");
			parametrosCorrectos = false;
		} else {
			usuarioCorreo = new StringBuilder(correo.substring(0, correo.indexOf("@")));
			if (usuarioCorreo.length() < 1) {
				parametrosCorrectos = false;
			} else {
				if (Character.isLetter(usuarioCorreo.charAt(0)) == false || usuarioCorreo.length() < 1) {
					System.out.println("Error, el usuario debe comenzar por una letra y tener más de un caracter");
					parametrosCorrectos = false;
				} else {
					for (int i = 1; i < usuarioCorreo.length() && parametrosCorrectos; i++) {
						if (Character.isLetter(usuarioCorreo.charAt(i)) == true
								|| Character.isDigit(usuarioCorreo.charAt(i)) == true
								|| usuarioCorreo.charAt(i) == '.') {
						} else {
							parametrosCorrectos = false;
						}
					}
				}
			}
		}

		return parametrosCorrectos;
	}

	private static String solicitarCoreo() {
		String correo;

		System.out.println("Inserte su correo:");
		correo = teclado.nextLine();

		return correo;
	}

}

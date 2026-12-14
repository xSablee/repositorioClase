//Un método al que se le pasa una cadena y que devuelva una nueva pero eliminando un comentario. El comentario estará entre el carácter guión -. Si el comentario no finaliza se borrará hasta el final. Si no tiene comentario se devolverá la misma cadena. Puedes suponer que la frase está bien formada.
//
//public static String textoSinComentario( String texto)
//
//Entrada del método: Andrés -el de la última fila- no vino ayer
//Salida del método: Andrés  no vino ayer
//
//Entrada del método: Andrés -el de la última fila
//Salida del método: Andrés
// 

package examenesArraysString;

import java.util.Scanner;

public class EXEJ2 {
	private static Scanner teclado = new Scanner (System.in);

	public static void main(String[] args) {
		String texto, textoComentario;
		
		System.out.println("Introduzca la frase con comentario: ");
		texto = teclado.nextLine();
		
		textoComentario = textoSinComentario(texto);
		System.out.println("La frase sin el comentario es:\n" + textoComentario);
	}

	public static String textoSinComentario(String texto) {
		String[] textoSeparadoPorGuion = texto.split("-");
		StringBuilder sbTextoSinComentario;
		
		if (textoSeparadoPorGuion.length == 2) {
			sbTextoSinComentario = new StringBuilder(textoSeparadoPorGuion[0]);
		} else { // como se valida que la frase está bien formado, no hará falta validar que no tenga guiones o que tenga más de 2 guiones
			sbTextoSinComentario = new StringBuilder(textoSeparadoPorGuion[0]);
			sbTextoSinComentario.append(textoSeparadoPorGuion[2]);
		}
		
		return sbTextoSinComentario.toString();
	}

}

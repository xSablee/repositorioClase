//Un método que comprueba si una frase empieza y acaba con la misma palabra. Se supone que la frase estará bien formada. No debe distinguir mayúsculas ni minúsculas.
//
//public static boolean empiezaYAcabaMismaPalabra(String texto)
//
//Ejemplos:
//Entrada: "Juan pero  que grande eres JUAN" devolverá true
//Entrada: "Juanito pero que grande eres JUAN" devolverá false

package examenesArraysString;

import java.util.Scanner;

public class EX1EJ1 {
	private static Scanner teclado = new Scanner(System.in);

	public static void main(String[] args) {
		String texto;
		boolean siEmpiezaYAcabePorLaMismaPalabra;
		
		System.out.println("Introduzca la frase:");
		texto = teclado.nextLine();
		
		siEmpiezaYAcabePorLaMismaPalabra = empiezaYAcabaMismaPalabra(texto);
		salidas(siEmpiezaYAcabePorLaMismaPalabra);
	}

	private static void salidas(boolean siEmpiezaYAcabePorLaMismaPalabra) {
		
		if (siEmpiezaYAcabePorLaMismaPalabra) {
			System.out.println("La frase empieza y acaba por la misma palabra");
		} else {
			System.out.println("La frase no empieza y acaba por la misma palabra");
		}
		
	}

	private static boolean empiezaYAcabaMismaPalabra(String texto) {
		boolean siEmpiezaYAcabePorLaMismaPalabra = true;
		String primeraPalabra, ultimaPalabra;

		String[] palabrasDeLaFrase = texto.split(" ");
		primeraPalabra = palabrasDeLaFrase[0].toLowerCase();
		ultimaPalabra = palabrasDeLaFrase[palabrasDeLaFrase.length-1].toLowerCase();
		
		if (!primeraPalabra.equals(ultimaPalabra)) {
			siEmpiezaYAcabePorLaMismaPalabra = false;
		}
		
		return siEmpiezaYAcabePorLaMismaPalabra;
	}

}

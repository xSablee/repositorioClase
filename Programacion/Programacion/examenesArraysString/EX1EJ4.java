//Método que informe si una cadena de caracteres que se pasa como teclado es un mes. Debe utilizar el siguiente array:
//
//private static final String [] MESES={"ENERO", "FEBRERO", "MARZO", "ABRIL","MAYO","JUNIO", "JULIO", "AGOSTO",...};
//
//public static boolean esUnMes (String mes)
 
package examenesArraysString;

import java.util.Scanner;

public class EX1EJ4 {
	private static final String [] MESES={"ENERO", "FEBRERO", "MARZO", "ABRIL","MAYO","JUNIO", "JULIO", "AGOSTO", "SEPTIEMRBE", "OCTUBRE", "NOVIEMBRE", "DICIEMBRE"};
	private static Scanner teclado = new Scanner (System.in);
	
	public static void main(String[] args) {
		String mes;
		boolean esMes;
		
		System.out.println("Inserte cadena que desea saber si es un mes:");
		mes = teclado.nextLine().toUpperCase();

		esMes = esUnMes(mes);
		if (esMes) {
			System.out.println("El caracter introducido es un mes");
		} else {
			System.err.println("El caracter introducido no es un mes");
		}
	}

	public static boolean esUnMes(String mes) {
		boolean esMes = false;
		
		for (int i = 0; i < MESES.length && !esMes; i++) {
			if (mes.equals(MESES[i])) {
				esMes = true;
			}
		}
		
		return esMes;
	}

}

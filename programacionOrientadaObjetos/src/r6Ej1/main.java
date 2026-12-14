//1. Crear una clase Rectangulo con los atributos longitud y ancho, cada uno con un valor predeterminado
//igual a 1. Proporcionar los métodos set y get para los atributos longitud y ancho respectivamente. El
//método set debe verificar que longitud y ancho contengan números reales mayores que cero y
//menores que 20. Además, proporcionar métodos que calculen el perímetro y el área del rectángulo.
//Escribir un método main que solicite los datos de un rectángulo y muestre cual es su área y su perímetro.
//Probar a introducir un dato incorrecto (mayor o igual que 20).

package r6Ej1;

import java.util.Scanner;

public class main {
	private static Scanner teclado  = new Scanner(System.in);

	public static void main(String[] args) {
		String salidaSolicitarLongitud = "Introduzca la longitud del rectángulo (mayor a 0 y menor a 20):";
		String salidaSolicitarAncho = "Introduzca el ancho del rectángulo (mayor a 0 y menor a 20)";
		
		Rectangulo rectangulo1 = new Rectangulo();
		
		System.out.println(salidaSolicitarLongitud);
		rectangulo1.setLongitud(Double.parseDouble(teclado.nextLine()));
		System.out.println(salidaSolicitarAncho);
		rectangulo1.setAncho(Double.parseDouble(teclado.nextLine()));
		
		String salidaPerimetro = "El perímetro del rectángulo es: " + rectangulo1.getPerimetro();
		System.out.println(salidaPerimetro);
		String salidaArea = "El área del rectángulo es: " + rectangulo1.getArea();
		System.out.println(salidaArea);
	}

}

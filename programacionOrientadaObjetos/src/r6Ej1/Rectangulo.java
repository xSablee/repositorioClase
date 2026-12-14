//1. Crear una clase Rectangulo con los atributos longitud y ancho, cada uno con un valor predeterminado
//igual a 1. Proporcionar los métodos set y get para los atributos longitud y ancho respectivamente. El
//método set debe verificar que longitud y ancho contengan números reales mayores que cero y
//menores que 20. Además, proporcionar métodos que calculen el perímetro y el área del rectángulo.
//Escribir un método main que solicite los datos de un rectángulo y muestre cual es su área y su perímetro.
//Probar a introducir un dato incorrecto (mayor o igual que 20).

package r6Ej1;

public class Rectangulo {

	private double longitud;
	private double ancho;
	private double perimetro;
	private double area;

	public Rectangulo(double longitud, double ancho) {
		super();
		this.longitud = longitud;
		this.ancho = ancho;
		calcularArea();
		calcularPerimetro();
	}

	public Rectangulo() {
		super();
		this.longitud = 1;
		this.ancho = 1;
		calcularArea();
		calcularPerimetro();
	}

	public double getLongitud() {
		return longitud;
	}

	public void setLongitud(double paramLongitud) {
		try {
			if (paramLongitud > 0 && paramLongitud < 20) {
				this.longitud = paramLongitud;
				calcularArea();
				calcularPerimetro();
			} else {
				throw new Exception();
			}

		} catch (Exception e) {
			String errorLongitudOAncho = "La longitud del rectángulo debe ser superior a 0 y menor a 20";
			System.out.println(errorLongitudOAncho);
		}

	}

	public double getAncho() {
		return ancho;
	}

	public void setAncho(double paramAncho) {
		try {
			if (paramAncho > 0 && paramAncho < 20) {
				this.ancho = paramAncho;
				calcularArea();
				calcularPerimetro();
			} else {
				throw new Exception();
			}

		} catch (Exception e) {
			String errorLongitudOAncho = "La longitud del rectángulo debe ser superior a 0 y menor a 20";
			System.out.println(errorLongitudOAncho);
		}
		
	}

	public double getPerimetro() {
		return perimetro;
	}

	public double getArea() {
		return area;
	}

	public void calcularArea() {
		this.area = this.longitud * this.ancho;
	}

		public void calcularPerimetro() {
			this.perimetro = 2 * this.longitud + 2 * this.ancho;
		}
}

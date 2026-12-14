package programació_apunts_proves;

public class Persona {

	String nombre;
	String DNI;
	int edad;

	public Persona(String nombre, String DNI, int edad) {

		this.nombre = nombre;
		this.DNI = DNI;
		this.edad = edad;

	}

	public void imprimir() {
		System.out.println("Hola! me llamo " + this.nombre);
		System.out.println("Mi DNI es " + this.DNI);
		System.out.println("Y mi edad es " + this.edad);
	}

	public void cumpleaños() {
		this.edad++;
	}

	public boolean mayorEdad() {
		if (this.edad >= 18) {
			return true;
		} else {
			return false;
		}
	}
}

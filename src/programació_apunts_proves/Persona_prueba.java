package programació_apunts_proves;

import java.util.Scanner;

public class Persona_prueba {

	public static void main(String[] args) {

		Scanner scan_n = new Scanner(System.in);
		Scanner scan_l = new Scanner(System.in);

		System.out.println("Dame un nombre:");
		String nombre = scan_l.nextLine();
		System.out.println("Dame un DNI:");
		String DNI = scan_l.nextLine();
		System.out.println("Dame una edad:");
		int edad = scan_n.nextInt();

		Persona p1 = new Persona(nombre, DNI, edad);
		Persona p2 = new Persona("Marc", "48257997H", 19);

		p1.imprimir();
		p2.imprimir();
		p2.cumpleaños();
		p2.imprimir();
		System.out.println(p2.mayorEdad());
	}

}

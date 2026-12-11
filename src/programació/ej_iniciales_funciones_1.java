package programació;

import java.util.Random;
import java.util.Scanner;

public class ej_iniciales_funciones_1 {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		Random random = new Random();
		int[] numeros = new int[10];
		int numComprobacion = 0;

		for (int i = 0; i < numeros.length; i++) {
			numeros[i] = random.nextInt(10) + 1;
		}

		System.out.println("Introduce el número que quieras comprobar (1-10):");
		numComprobacion = scan.nextInt();

		int numExiste = buscar(numComprobacion, numeros);

		if (numExiste == -1) {
			System.out.println("El número introducido no está en el array aleatorio");
		} else {
			System.out.println("El número introducido está en el array aleatorio");
			System.out.println("Está en la posición " + numExiste);
		}

		System.out.println("La array es la siguiente:");

		for (int i = 0; i < numeros.length; i++) {
			System.out.print(numeros[i] + " ");
		}
	}

	public static int buscar(int numero, int[] array) {

		int numExiste = -1;

		for (int i = 0; i < array.length; i++) {
			if (numero == array[i]) {
				numExiste = i + 1;
			}
		}
		return numExiste;
	}
}

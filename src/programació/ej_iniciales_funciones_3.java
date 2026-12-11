package programació;

import java.util.Random;

public class ej_iniciales_funciones_3 {

	public static void main(String[] args) {

		Random random = new Random();
		int[] numeros = new int[3];

		for (int i = 0; i < numeros.length; i++) {
			numeros[i] = random.nextInt(10) + 1;
		}

		boolean creciente = esCreciente(numeros);

		if (creciente == true) {
			System.out.println("La cadena es creciente");
		} else {
			System.out.println("La cadena no es creciente");
		}

		System.out.println("Cadena: ");

		for (int i = 0; i < numeros.length; i++) {
			System.out.println(numeros[i]);
		}

	}

	public static boolean esCreciente(int[] array) {

		for (int i = 0; i < array.length; i++) {
			if (array[i] > array[i + 1]) {
				return false;
			}
		}
		return true;
	}

}

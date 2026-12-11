package programació;

import java.util.Scanner;

public class ej_iniciales_funciones_2 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);

		System.out.println("Introduce la primera cadena:");
		String cadena1 = scan.nextLine();

		System.out.println("Introduce la segunda cadena:");
		String cadena2 = scan.nextLine();

		char[] array1 = cadena1.toCharArray();
		char[] array2 = cadena2.toCharArray();

		boolean resultado = comparar(array1, array2);

		if (resultado == true) {
			System.out.println("Las cadenas son iguales");
		} else {
			System.out.println("Las cadenas son diferentes");
		}

		scan.close();
	}

	public static boolean comparar(char[] array1, char[] array2) {

		if (array1.length != array2.length) {
			return false;
		}

		for (int i = 0; i < array1.length; i++) {
			if (array1[i] != array2[i]) {
				return false;
			}
		}
		return true;
	}
}

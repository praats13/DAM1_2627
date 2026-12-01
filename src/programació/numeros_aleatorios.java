package programació;

import java.util.Random;
import java.util.Scanner;

public class numeros_aleatorios {

	public static void main(String[] args) {

		Random rand = new Random();
		Scanner scan = new Scanner(System.in);

		int upperbound = 26;
		int int_random = rand.nextInt(upperbound);

		int nivel = 0;
		int respuesta = 0;
		int intentos_restantes = 0;
		String jugar_con_intentos = "";

		System.out.println("Quieres jugar con intentos? (SI/NO)");
		jugar_con_intentos = scan.nextLine();

		if (jugar_con_intentos.toUpperCase().equals("SI")) {
			intentos_si(nivel, respuesta, intentos_restantes, int_random, scan);
		} else if (jugar_con_intentos.toUpperCase().equals("NO")) {
			intentos_no(respuesta, int_random, scan);
		} else {
			System.out.println("Introduce SI o NO:");
			jugar_con_intentos = scan.nextLine();
		}

		scan.close();
	}

	public static void intentos_si(int nivel, int respuesta, int intentos_restantes, int int_random, Scanner scan) {
		System.out.println("Introduce la dificultad del juego (1-3)");
		nivel = scan.nextInt();

		// System.out.println(int_random);

		if (nivel == 1) {
			intentos_restantes = 4;

			System.out.println("Nivel fácil seleccionado");
			System.out.println("Introduce un número (0-25)");
			respuesta = scan.nextInt();

			comprobacion_num(intentos_restantes, respuesta, int_random, scan);
		}

		if (nivel == 2) {
			intentos_restantes = 3;

			System.out.println("Nivel medio seleccionado");
			System.out.println("Introduce un número (0-25)");
			respuesta = scan.nextInt();

			comprobacion_num(intentos_restantes, respuesta, int_random, scan);
		}

		if (nivel == 3) {
			intentos_restantes = 2;

			System.out.println("Nivel difícil seleccionado");
			System.out.println("Introduce un número (0-25)");
			respuesta = scan.nextInt();

			comprobacion_num(intentos_restantes, respuesta, int_random, scan);
		}
	}

	public static void intentos_no(int respuesta, int int_random, Scanner scan) {
		System.out.println("Nivel sin intentos seleccionado");
		respuesta = -1;

		comprobacion_num2(respuesta, int_random, scan);
	}

	public static void comprobacion_num(int intentos_restantes, int respuesta, int int_random, Scanner scan) {
		while (intentos_restantes > 0) {
			System.out.println("Intentos restantes: " + intentos_restantes);
			if (respuesta > int_random) {
				System.out.println("el número es mas pequeño que " + respuesta);
				respuesta = scan.nextInt();
				intentos_restantes--;
			} else if (respuesta < int_random) {
				System.out.println("el número es mas grande que " + respuesta);
				respuesta = scan.nextInt();
				intentos_restantes--;
			} else if (respuesta == int_random) {
				System.out.println("Felicidades, has ganado!");
				intentos_restantes = -1;
			}

			if (intentos_restantes == 0) {
				System.out.println("Te has quedado sin intentos, has perdido");
			}

		}
	}

	public static void comprobacion_num2(int respuesta, int int_random, Scanner scan) {
		while (respuesta != int_random) {
			System.out.println("Introduce un número (0-25)");
			respuesta = scan.nextInt();

			if (respuesta > int_random) {
				System.out.println("el número es mas pequeño que " + respuesta);
			} else if (respuesta < int_random) {
				System.out.println("el número es mas grande que " + respuesta);
			} else {
				System.out.println("Felicidades, has ganado!");
			}
		}
	}

}
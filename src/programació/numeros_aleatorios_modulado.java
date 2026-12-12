package programació;

import java.util.Random;
import java.util.Scanner;

public class numeros_aleatorios_modulado {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		Random rand = new Random();

		int secreto = rand.nextInt(26);
		int intentos = elegirIntentos(scan);
		boolean ganado = false;

		System.out.println("Introduce un número (0-25)");

		while (!ganado && intentos != 0) {
			if (intentos > 0) {
				System.out.println("Intentos restantes: " + intentos);
			}

			int respuesta = scan.nextInt();
			int resultado = comprobarNumero(respuesta, secreto);

			if (resultado == 0) {
				ganado = true;
			} else {
				if (resultado > 0) {
					System.out.println("El número es más pequeño que " + respuesta);
				} else {
					System.out.println("El número es más grande que " + respuesta);
				}
				if (intentos > 0) {
					intentos--;
				}
			}
		}

		if (ganado) {
			System.out.println("Felicidades, has ganado!");
		} else {
			System.out.println("Te has quedado sin intentos, has perdido. Era el " + secreto);
		}

		scan.close();
	}

	public static int elegirIntentos(Scanner scan) {
		System.out.println("¿Quieres jugar con número de intentos limitado? (si/no)");
		String opcion = scan.next().toLowerCase();

		while (!opcion.equals("si") && !opcion.equals("no")) {
			System.out.println("Respuesta no válida (si/no):");
			opcion = scan.next().toLowerCase();
		}

		if (opcion.equals("no")) {
			return -1;
		}

		System.out.println("Introduce la dificultad del juego (1-3)");
		int nivel = scan.nextInt();
		while (nivel < 1 || nivel > 3) {
			System.out.println("Dificultad no válida (1-3):");
			nivel = scan.nextInt();
		}

		return 5 - nivel;
	}

	public static int comprobarNumero(int respuesta, int secreto) {
		if (respuesta > secreto) {
			return 1;
		} else if (respuesta < secreto) {
			return -1;
		}
		return 0;
	}
}

package programació;

import java.util.Random;
import java.util.Scanner;

public class piedra_papel_tijeras_modulado {

	static String[] nombres = { "Piedra", "Papel", "Tijera", "Lagarto", "Spock" };

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		Random random = new Random();

		System.out.println("==================================\n");
		System.out.println("Bienvenido a PPTLS\n");

		String modo = pedirModo(scan);
		String seguir = "si";

		while (seguir.equals("si")) {

			if (modo.equals("1")) {
				jugarDosJugadores(scan);
			} else {
				jugarIA(scan, random);
			}

			seguir = preguntarSiNo(scan, "¿Quieres seguir jugando?");

			if (seguir.equals("si")) {
				if (preguntarSiNo(scan, "¿Quieres cambiar de modo de juego?").equals("si")) {
					modo = pedirModo(scan);
				}
			}
		}

		System.out.println("==================================\n");
		System.out.println("Hasta la próxima!\n");
		scan.close();
	}

	public static String pedirModo(Scanner scan) {
		System.out.println("Elige el modo de juego\n");
		System.out.println("MODO JUGADOR CONTRA JUGADOR (1)");
		System.out.println("MODO JUGADOR CONTRA IA (2)");
		String modo = scan.nextLine();

		while (!modo.equals("1") && !modo.equals("2")) {
			System.out.println("Introduce un modo de juego válido (1-2):");
			modo = scan.nextLine();
		}
		return modo;
	}

	public static String preguntarSiNo(Scanner scan, String pregunta) {
		System.out.println(pregunta + " (si/no)");
		String r = scan.nextLine().toLowerCase();

		while (!r.equals("si") && !r.equals("no")) {
			System.out.println("Introduce una respuesta válida (si/no):");
			r = scan.nextLine().toLowerCase();
		}
		return r;
	}

	public static boolean esMovimientoValido(String tirada) {
		return tirada.equals("0") || tirada.equals("1") || tirada.equals("2") || tirada.equals("3")
				|| tirada.equals("4");
	}

	public static int pedirTirada(Scanner scan, String jugador) {
		System.out.println("==================================\n");
		System.out.println(jugador + " - Introduce tu tirada\n");
		System.out.println("Piedra (0)");
		System.out.println("Papel (1)");
		System.out.println("Tijera (2)");
		System.out.println("Lagarto (3)");
		System.out.println("Spock (4)");

		String tirada = scan.nextLine();
		while (!esMovimientoValido(tirada)) {
			System.out.println("Tirada no permitida. Introduce una tirada válida (0-4):");
			tirada = scan.nextLine();
		}
		return Integer.parseInt(tirada);
	}

	public static int hayGanador(int a, int b) {
		if (a == b) {
			return 0;
		}
		if ((a == 0 && (b == 2 || b == 3)) || (a == 1 && (b == 0 || b == 4)) || (a == 2 && (b == 1 || b == 3))
				|| (a == 3 && (b == 4 || b == 1)) || (a == 4 && (b == 0 || b == 2))) {
			return 1;
		}
		return 2;
	}

	public static void jugarDosJugadores(Scanner scan) {
		int t1 = pedirTirada(scan, "Jugador 1");
		int t2 = pedirTirada(scan, "Jugador 2");

		System.out.println("==================================\n");
		System.out.println("Jugador 1: " + nombres[t1] + " | Jugador 2: " + nombres[t2]);

		int ganador = hayGanador(t1, t2);
		if (ganador == 0) {
			System.out.println("Empate\n");
		} else {
			System.out.println("Jugador " + ganador + " ha ganado\n");
		}
	}

	public static void jugarIA(Scanner scan, Random random) {
		int t1 = pedirTirada(scan, "Jugador 1");
		int tIA = random.nextInt(5);

		System.out.println("==================================\n");
		System.out.println("Jugador 1: " + nombres[t1] + " | La IA ha tirado: " + nombres[tIA]);

		int ganador = hayGanador(t1, tIA);
		if (ganador == 0) {
			System.out.println("Empate\n");
		} else if (ganador == 1) {
			System.out.println("Jugador 1 ha ganado\n");
		} else {
			System.out.println("IA ha ganado\n");
		}
	}
}

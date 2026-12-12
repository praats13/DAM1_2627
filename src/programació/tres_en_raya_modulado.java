package programació;

import java.util.Random;
import java.util.Scanner;

public class tres_en_raya_modulado {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		Random random = new Random();

		System.out.println("Elige el modo de juego");
		System.out.println("JUGADOR CONTRA JUGADOR (1)");
		System.out.println("JUGADOR CONTRA IA (2)");
		int modo = scan.nextInt();

		while (modo != 1 && modo != 2) {
			System.out.println("Introduce un modo válido (1-2):");
			modo = scan.nextInt();
		}

		if (modo == 1) {
			jugarDosJugadores(scan);
		} else {
			jugarIA(scan, random);
		}

		scan.close();
	}

	public static String[][] crearTablero() {
		String[][] tablero = new String[3][3];
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				tablero[i][j] = " ";
			}
		}
		return tablero;
	}

	public static void mostrarTablero(String[][] tablero) {
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				System.out.print("[" + tablero[i][j] + "]");
			}
			System.out.println();
		}
	}

	public static boolean movimientoValido(String[][] tablero, int fila, int columna) {
		if (fila < 0 || fila > 2 || columna < 0 || columna > 2) {
			return false;
		}
		return tablero[fila][columna].equals(" ");
	}

	public static boolean hayGanador(String[][] t) {
		for (int i = 0; i < 3; i++) {
			if (!t[i][0].equals(" ") && t[i][0].equals(t[i][1]) && t[i][0].equals(t[i][2])) {
				return true;
			}
			if (!t[0][i].equals(" ") && t[0][i].equals(t[1][i]) && t[0][i].equals(t[2][i])) {
				return true;
			}
		}

		if (!t[1][1].equals(" ")) {
			if (t[0][0].equals(t[1][1]) && t[1][1].equals(t[2][2])) {
				return true;
			}
			if (t[0][2].equals(t[1][1]) && t[1][1].equals(t[2][0])) {
				return true;
			}
		}
		return false;
	}

	public static void turnoHumano(Scanner scan, String[][] tablero, String jugador) {
		System.out.println("Turno de " + jugador);
		System.out.println("Introduce una fila (0-2):");
		int fila = scan.nextInt();
		System.out.println("Introduce una columna (0-2):");
		int columna = scan.nextInt();

		while (!movimientoValido(tablero, fila, columna)) {
			System.out.println("Posición no válida u ocupada, dale de nuevo:");
			System.out.println("Introduce una fila (0-2):");
			fila = scan.nextInt();
			System.out.println("Introduce una columna (0-2):");
			columna = scan.nextInt();
		}
		tablero[fila][columna] = jugador;
	}

	public static void turnoIA(Random random, String[][] tablero, String jugador) {
		System.out.println("Turno de la IA (" + jugador + ")");
		int fila = random.nextInt(3);
		int columna = random.nextInt(3);

		while (!movimientoValido(tablero, fila, columna)) {
			fila = random.nextInt(3);
			columna = random.nextInt(3);
		}
		tablero[fila][columna] = jugador;
	}

	public static void jugarDosJugadores(Scanner scan) {
		String[][] tablero = crearTablero();
		String jugador = "X";
		boolean ganador = false;

		for (int turno = 0; turno < 9 && !ganador; turno++) {
			turnoHumano(scan, tablero, jugador);
			mostrarTablero(tablero);
			ganador = hayGanador(tablero);

			if (ganador) {
				System.out.println("¡Ha ganado " + jugador + "!");
			} else {
				jugador = jugador.equals("X") ? "O" : "X";
			}
		}

		if (!ganador) {
			System.out.println("Empate");
		}
	}

	public static void jugarIA(Scanner scan, Random random) {
		String[][] tablero = crearTablero();
		String jugador = "X";
		boolean ganador = false;

		for (int turno = 0; turno < 9 && !ganador; turno++) {
			if (jugador.equals("X")) {
				turnoHumano(scan, tablero, jugador);
			} else {
				turnoIA(random, tablero, jugador);
			}
			mostrarTablero(tablero);
			ganador = hayGanador(tablero);

			if (ganador) {
				System.out.println(jugador.equals("X") ? "¡Has ganado!" : "¡Ha ganado la IA!");
			} else {
				jugador = jugador.equals("X") ? "O" : "X";
			}
		}

		if (!ganador) {
			System.out.println("Empate");
		}
	}
}

package programació;

import java.util.Scanner;

public class Actividad4_TresEnJava {

	public static void main(String[] args) {

		String[][] tablero = new String[3][3];
		String J1 = "X";
		String J2 = "O";
		int fila = 0;
		int columna = 0;
		Scanner scan = new Scanner(System.in);
		String jugador = J1;
		boolean hayGanador = false;

		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				tablero[i][j] = " ";
			}
		}

		for (int z = 0; z < 9 && !hayGanador; z++) {
			System.out.println("Turno de " + jugador);
			System.out.println("Introduce una fila (0-2):");
			fila = scan.nextInt();
			System.out.println("Introduce una columna (0-2):");
			columna = scan.nextInt();

			while (fila < 0 || fila > 2 || columna < 0 || columna > 2 || !tablero[fila][columna].equals(" ")) {
				System.out.println("Posición no válida u ocupada, dale de nuevo:");
				System.out.println("Introduce una fila (0-2):");
				fila = scan.nextInt();
				System.out.println("Introduce una columna (0-2):");
				columna = scan.nextInt();
			}

			tablero[fila][columna] = jugador;

			for (int i = 0; i < 3; i++) {
				for (int j = 0; j < 3; j++) {
					System.out.print("[" + tablero[i][j] + "]");
				}
				System.out.println();
			}

			for (int i = 0; i < 3; i++) {
				if (!tablero[i][0].equals(" ") && tablero[i][0].equals(tablero[i][1])
						&& tablero[i][0].equals(tablero[i][2])) {
					hayGanador = true;
				}
				if (!tablero[0][i].equals(" ") && tablero[0][i].equals(tablero[1][i])
						&& tablero[0][i].equals(tablero[2][i])) {
					hayGanador = true;
				}
			}

			if (!tablero[1][1].equals(" ")) {
				if (tablero[0][0].equals(tablero[1][1]) && tablero[1][1].equals(tablero[2][2])) {
					hayGanador = true;
				}
				if (tablero[0][2].equals(tablero[1][1]) && tablero[1][1].equals(tablero[2][0])) {
					hayGanador = true;
				}
			}

			if (hayGanador) {
				System.out.println("¡Ha ganado " + jugador + "!");
			} else {
				if (jugador.equals(J1)) {
					jugador = J2;
				} else {
					jugador = J1;
				}
			}
		}

		if (!hayGanador) {
			System.out.println("Empate");
		}

		scan.close();
	}
}
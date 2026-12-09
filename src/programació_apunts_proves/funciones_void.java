package programació_apunts_proves;

public class funciones_void {

	public static void main(String[] args) {

		int[] numeros = { 1, 2, 3, 4, 5, 6 };
		int[] numeros2 = { 6, 7, 8, 9, 10 };

		int media1 = hacerMedia(numeros);
		int media2 = hacerMedia(numeros2);

		if (media1 < media2) {
			System.out.println("La media 2 es más grande");
		} else {
			System.out.println("La media 1 es más grande");
		}

	}

	public static int hacerMedia(int[] lista) {

		int total = 0;

		for (int i = 0; i < lista.length; i++) {
			total += lista[i];
		}
		total = total / lista.length;

		System.out.println("La media es: " + total);

		return total;
	}

}

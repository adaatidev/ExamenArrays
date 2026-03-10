package examen;

import java.util.Scanner;

public class ExamenArraysFunciones {

	private static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {

		// EL CÓDIGO VA PERFECTAMENTE, SOLO HAY UN ERROR, NO SE ALMACENA LA FILA NI LA
		// COLUMNA, NO HE PODIDO SOLUCIONARLO :(

		char[][] sala = new char[6][10];

		int fila = 0;
		int columna = 0;
		int numeroPersonas = 0;
		int respuesta = 0;

		char estado;

		inicializaSala(sala);

		do {
			System.out.println("TEATRO");
			System.out.println("1.	Mostrar sala");
			System.out.println("2.	Reservar asiento suelto");
			System.out.println("3.	Reservar grupo en una fila");
			System.out.println("4.	Confirmar reservas (R -> O)");
			System.out.println("5.	Cancelar reservas (R -> L)");
			System.out.println("6.	Estadísticas");
			System.out.println("7.	Salir");
			respuesta = sc.nextInt();
			comprobacion(sala, fila, columna, numeroPersonas, respuesta);
			System.out.println();
		} while (respuesta != 7);

	}

	// INICIALIZA TODA LA SALA A 'L'
	private static void inicializaSala(char[][] sala) {
		for (int i = 0; i < sala.length; i++) {
			for (int j = 0; j < sala[i].length; j++) {
				sala[i][j] = 'L';
			}
		}
	}

	// COMPRUEBA LA FILA, LA COLUMNA DEL ASIENTO Y LO ALMACENA
	private static void comprobacion(char[][] sala, int fila, int columna, int numeroPersonas, int respuesta) {

		if (respuesta == 2) {
			System.out.println("Introduzca su fila: ");
			fila = sc.nextInt();
			System.out.println("Introduzca su columna: ");
			columna = sc.nextInt();
			if (esPosicionValida(sala, fila, columna)) {
				System.out.println("Ha reservado el asiento " + fila + columna);
			}
		} else if (respuesta == 3) {
			System.out.println("Introduzca su fila: ");
			fila = sc.nextInt();
			System.out.println("Introduzca el número de personas: ");
			numeroPersonas = sc.nextInt();
		} else {
			respuestaMenu(respuesta, sala, fila, columna, numeroPersonas);
		}
	}

	// MENÚ DE FUNCIONES
	private static void respuestaMenu(int respuesta, char[][] sala, int fila, int columna, int numeroPersonas) {
		switch (respuesta) {
		case 1 -> pintarSala(sala);
		case 2 -> reservarAsiento(sala, fila, columna);
		case 3 -> reservarGrupoEnFila(sala, fila, numeroPersonas);
		case 4 -> confirmarReservas(sala);
		case 5 -> cancelarReservas(sala);
		case 6 -> mostrarEstadisticas(sala);
		case 7 -> System.out.println("Has salido del programa");
		default -> System.out.println("Opción no válida");
		}
	}

	// IMPRIME LA TABLA DE LA SALA INCLYENDO EL NÚMERO DE LA COLUMNA Y LA LETRA DE
	// LA FILA
	private static void pintarSala(char[][] sala) {

		System.out.print("  ");
		for (int i = 1; i <= sala[0].length; i++) {
			System.out.print(i + " ");
		}
		System.out.println();
		for (int i = 0; i < sala.length; i++) {
			char letraFila = (char) ('A' + i);
			System.out.print(letraFila + " ");

			for (int j = 0; j < sala[i].length; j++) {
				System.out.print(sala[i][j] + " ");
			}
			System.out.println();
		}
	}

	// DEVUELVE TRUE SI LA FILA Y LA COLUMNA ESTÁN DENTRO DEL RANGO DE LA MATRIZ
	private static boolean esPosicionValida(char[][] sala, int fila, int columna) {
		boolean valido = true;
		if (fila < 0 || fila >= sala.length || columna < 0 || columna >= sala[0].length) {
			System.out.println("Posición inválida");
			valido = false;
		}
		return valido;
	}

	// DEVUELVE CUÁNTOS ASIENTOS HAY DE UN ESTADO EN CONCRETO
	private static int contarEstado(char[][] sala, char estado) {
		int contador = 0;
		for (int i = 0; i < sala.length; i++) {
			for (int j = 0; j < sala[i].length; j++) {
				if (sala[i][j] == estado) {
					contador++;
				}
			}
		}
		return contador;
	}

	// RESERVA ASIENTO MIENTRAS QUE LA POSICIÓN SEA VÁLIDA, DEVUELVE TRUE SI LA
	// OPERACÓN SE RELIZA, FALSE SI NO SE PUEDE
	private static boolean reservarAsiento(char[][] sala, int fila, int columna) {
		boolean libre = false;
		while (esPosicionValida(sala, fila, columna)) {
			if (sala[fila + 1][columna + 1] == 'L') {
				sala[fila + 1][columna + 1] = 'R';
				libre = true;
			} else {
				libre = false;
			}
		}
		return libre;
	}

	// RESERVA GRUPO DE PERSONAS EN FILA
	private static int[] reservarGrupoEnFila(char[][] sala, int fila, int numeroPersonas) {
		int[] columnaInicioFin = new int[2];
		int contador = 0;

		for (int i = 0; i < sala.length; i++) {
			for (int j = 0; j < sala[i].length; j++) {
				if (sala[fila + 1][j + 1] == 'L') {
					contador++;
					// sala[fila + 1][j + 1] = 'R';
				}
			}
			if (contador == numeroPersonas) {
				System.out.println("Ha reservado " + numeroPersonas + " asientos en la fila " + fila);
			} else {
				System.out.println("No se ha podido realizar la reserva");
			}
			contador = 0;
		}
		return columnaInicioFin;
	}

	// CONFIRMA LAS RESERVAS
	private static void confirmarReservas(char[][] sala) {
		System.out.println("Introduzca su fila: ");
		int fila = sc.nextInt();
		System.out.println("Introduzca su fila: ");
		int columna = sc.nextInt();
		sala[fila][columna] = 'O';
	}

	// CANCELA LAS RESERVAS
	private static void cancelarReservas(char[][] sala) {
		System.out.println("Introduzca su fila: ");
		int fila = sc.nextInt();
		System.out.println("Introduzca su fila: ");
		int columna = sc.nextInt();
		sala[fila][columna] = 'L';
	}

	// MUESTRA LAS ESTADÍSTICAS
	private static void mostrarEstadisticas(char[][] sala) {
		int asientosTotales = 6 * 10;
		double porcentajeOcupacionReal;

		System.out.println("Asientos libres: " + contarEstado(sala, 'L'));
		System.out.println("Asientos reservados: " + contarEstado(sala, 'R'));
		System.out.println("Asientos ocupados: " + contarEstado(sala, 'O'));
		porcentajeOcupacionReal = (contarEstado(sala, 'O') * 100) / asientosTotales;
		System.out.println("Porcentaje de ocupación real respecto al total: " + porcentajeOcupacionReal + "%");
		System.out.println("Fila con más ocupados: ");
	}

}
package UD_5_menus_matrices;
import java.util.Scanner;
import java.util.Arrays;

public class ejercicio_2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		final int FILAS = 8;
		final int COLUM = 10;
		final double PRECIO = 8.50;
		char[][] sala = new char[FILAS][COLUM];
		
		//Inicializar la matriz
		for(int i=0; i< FILAS; i++) {
			for(int j=0; j<COLUM; j++) {
				sala[i][j] = 'L';
			}
		}
		
		int opt;
		do {
			mostrarMenu();
			opt = sc.nextInt();
			switch(opt) {
				case 1: mostrarSala(sala); break;
				case 2: reservarButaca(sala, sc); break;
				case 3: cancelarReserva(sala, sc); break;
				case 4: reservarContiguas(sala, sc); break;
				case 5: mostrarEstadisticas(sala, PRECIO); break;
				case 6: System.out.print("Hasta luego!"); break;
				default: System.out.print("Opcion no valida");
			}
		}while(opt!=6);
	}
	
	public static void mostrarMenu() {
		System.out.print("\nGESTIÓN DE BUTACAS DE CINE\n"
				+ "1.Mostrar mapa de la sala\n"
				+ "2. Reservar una butaca\n"
				+ "3. Cancelar una reserva\n"
				+ "4. Reservar N butacas contiguas en una misma fila\n"
				+ "5. Mostrar estadísticas\n"
				+ "6. Salir\n"
				+ "Elige una opción: ");
	}

	public static void mostrarSala(char[][] sala) {
        System.out.println("\n          --- PANTALLA ---");
        System.out.print("     ");
        for (int j = 0; j < sala[0].length; j++) {
            System.out.print((j + 1) + "  ");
        }
        System.out.println("\n   --------------------------------");
        for (int i = 0; i < sala.length; i++) {
            System.out.printf("F%d | ", (i + 1));
            for (int j = 0; j < sala[i].length; j++) {
                System.out.print(sala[i][j] + "  ");
            }
            System.out.println();
        }
        System.out.println("\nLeyenda: [L] Libre | [O] Ocupada");
	}
	
	public static void reservarButaca(char[][] sala, Scanner sc) {
		int[] coords = pedirCoords(sala, sc);
		int fila = coords[0];
		int col = coords[1];
		
		if(sala[fila][col] == 'L') {
			sala[fila][col] = 'O';
			System.out.print("Reserva realizada");
		}else {
			System.out.print("Error: La butaca está ocupada");
		}
	}
	
	public static void cancelarReserva(char[][] sala, Scanner sc) {
		int[] coords = pedirCoords(sala, sc);
		int fila = coords[0];
		int col = coords[1];
		
		if(sala[fila][col] == 'O') {
			sala[fila][col] = 'L';
			System.out.print("Reserva cancelada correctamente");
		}else {
			System.out.print("Error: Esa butaca ya estaba libre");
		}
	}
	
	public static void reservarContiguas(char[][] sala, Scanner sc) {
		System.out.print("Cuantas butacas quieres reservar?");
		int n = sc.nextInt();
		if (n <= 0 || n > sala[0].length) {
            System.out.println("Error: Número de butacas no válido.");
            return;
        }
		
		boolean reservado = false;
		for(int i=0; i<sala.length && !reservado; i++) {
			int cont =0;
			for(int j=0; j<sala[i].length; j++) {
				if(sala[i][j] == 'L') {
					cont++;
					if(cont == n) {
						//Marcar n butacas
					}
				}else {
					cont = 0;
				}
			}
		}
	}
	
	public static void mostrarEstadisticas(char[][] sala, double precioEntrada) {
		int ocupadas = 0;
		int totalButacas = sala.length * sala[0].length;
		for(int i=0; i < sala.length; i++) {
			for(int j=0; j< sala[i].length; j++) {
				if(sala[i][j] == 'O') {
					ocupadas++;
				}
			}
		}
		System.out.print("Total recaudacion: " + (ocupadas * precioEntrada));
		System.out.print("Porc de ocupacion: " + ((double)(ocupadas/totalButacas))*100);
	}
	
	public static int[] pedirCoords(char[][] sala, Scanner sc) {
		int[] result = new int[2];
		while(true) {
			System.out.print("Introduce la fila: ");
			int fila = sc.nextInt();
			System.out.print("Introduce la columna: ");
			int col = sc.nextInt();
			
			if(!(fila >= 0 && fila < sala.length && col >= 0 && col < sala[0].length)) {
				System.out.print("Fila o columna fuera de rango");
			}else {
				result[0] = fila;
				result[1] = col;
				return result;
			}
		}
	}
}
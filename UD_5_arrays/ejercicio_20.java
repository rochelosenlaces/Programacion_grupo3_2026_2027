package UD_5_arrays;
import java.util.Scanner;
import java.util.Arrays;

public class ejercicio_20 {
    static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
	    char[][] tablero = {
	            {' ', ' ', ' '},
	            {' ', ' ', ' '},
	            {' ', ' ', ' '}
	        };
	    char jugadorAct = 'X';
	    int turnos = 0;
	    boolean juegoTerminado = false;
	    
	    while(!juegoTerminado && turnos < 9) {
	    	mostrarTablero(tablero);
	    	System.out.println("Turno de: " + jugadorAct);
	    	System.out.print("Dime la fila (0-2): ");
	    	int fila = sc.nextInt();
	    	System.out.print("Dime la columna (0-2): ");
	    	int col = sc.nextInt();
	    	
	    	if(fila < 0 || fila > 2 || col < 0 || col > 2) {
	    		System.out.print("No se puede poner aqui");
	    		continue;
	    	}
	    	
	    	if(tablero[fila][col] != ' ') {
	    		System.out.print("Celda ocupada");
	    		continue;
	    	}
	    	tablero[fila][col] = jugadorAct;
	    	turnos++;
	    	
	    	mostrarTablero(tablero);
	    	if(hayVictoria(tablero, jugadorAct)) {
	    		System.out.print("Ha ganado el jugador: " + jugadorAct);
	    		juegoTerminado = true;
	    	}else if(turnos == 9) {
	    		System.out.print("Hay un empate");
	    	}else {
	    		jugadorAct = (jugadorAct == 'X') ? '0' : 'X';
	    	}
	    }
	}
	
	public static void mostrarTablero(char[][] t) {
	    System.out.println("    0   1   2");
	    System.out.println("  +---+---+---+");
	    for (int i = 0; i < 3; i++) {
	        System.out.print(i + " | ");
	        for (int j = 0; j < 3; j++) {
	            // Si la celda está vacía ('\0'), imprimimos un espacio
	            char celda = (t[i][j] == '\0') ? ' ' : t[i][j];
	            System.out.print(celda + " | ");
	        }
	        System.out.println(); // Salto de línea al terminar la fila
	        System.out.println("  +---+---+---+");
	    }
	    System.out.println();
	}
	
	public static boolean hayVictoria(char [][] t, char pos) {
		for(int i=0; i<3; i++) {
			//Filas y cols
			if((t[i][0] == pos && t[i][1] == pos && t[i][2] == pos) ||
			   (t[0][i] == pos && t[1][i] == pos && t[2][i] == pos)) {
				return true;
			}
		}
		//Diagonales
		return((t[0][0] == pos && t[1][1] == pos && t[2][2] == pos) ||
			   (t[0][2] == pos && t[1][1] == pos && t[2][0] == pos));
	}
}
package UD_5_menus_matrices;
import java.util.Scanner;
import java.util.Arrays;
import java.util.Random;

public class ejercicio_5 {

	public static void main(String[] args) {
		final int TAMANO = 6;
		final int TOTAL_BARCOS = 4;
		final int MAX_INT = 12;
		int intentosRestantes = MAX_INT;
		int barcosHundidos = 0;
		char[][] tablero = new char[TAMANO][TAMANO];
		boolean sonar = false;
		boolean partidaTerminada = false;
		Scanner sc = new Scanner(System.in);
        Random random = new Random();
        
        //Inicio tablero
        for(int i=0; i < TAMANO; i++) {
        	for(int j=0; j < TAMANO; j++) {
        		tablero[i][j] = '~';
        	}
        }
        
        //Colocar barcos
        int barcosColocados = 0;
        while(barcosColocados < TOTAL_BARCOS) {
        	int fila = random.nextInt(TAMANO);
        	int col = random.nextInt(TAMANO);
        	if(tablero[fila][col] == '~') {
        		tablero[fila][col] = 'B';
        		barcosColocados++;
        	}
        }
        
        System.out.println("Bienvenida! Tienes " + MAX_INT + " intentos");
        while(!partidaTerminada && intentosRestantes > 0 && barcosHundidos < TOTAL_BARCOS) {
        	mostrarMenu();
        	int opt = sc.nextInt();
        	switch(opt) {
        	case 1: mostrarTablero(tablero, false); break;
        	case 2:
        		if(realizarDisparo(tablero, sc)) {
        			barcosHundidos++;        			
        		}
        		intentosRestantes--;
        		break;
        	case 3:
        		if(usarSonar(tablero, sc, sonar)) {
        			sonar = true;
        		}
        		break;
        	case 4:
        		System.out.print("Te has rendido");
        		mostrarTablero(tablero, true);
        		partidaTerminada = true;
        		break;
        	default:
        		System.out.print("Opcion no valida");
        	}
        }
	}
	
	public static void mostrarMenu() {
        System.out.print(
                "1. Ver tablero visible\n" +
                "2. Realizar disparo\n" +
                "3. Usar sonar\n" +
                "4. Rendirse\n" +
                "Elige una opción (1-4): ");
	}

	public static void mostrarTablero(char[][] tablero, boolean barcosVisibles) {
	 System.out.println("\n  Tablero Actual:");
        System.out.print("  ");
        for (int j = 0; j < tablero.length; j++) {
            System.out.print(j + " ");
        }
        System.out.println();
        for (int i = 0; i < tablero.length; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < tablero[i].length; j++) {
                if (!barcosVisibles && tablero[i][j] == 'B') {
                    System.out.print("~ ");
                } else {
                    System.out.print(tablero[i][j] + " ");
                }
            }
            System.out.println();
        }
	}

	public static boolean realizarDisparo(char[][] tablero, Scanner sc) {
		int fila = -1;
		int col = -1;
		boolean impacto = false;
	
		while(!impacto) {
			System.out.print("Dame una fila: ");
			fila = sc.nextInt();
			System.out.print("Dame una columna: ");
			col = sc.nextInt();
			
			if(fila >= 0 && fila < tablero.length && col >=0 && col < tablero[0].length) {
				if(tablero[fila][col] == 'X' || tablero[fila][col] == 'T') {
					System.out.print("Ya habias impactado ahi");
				}else {
					impacto = true;
				}
			}else {
				System.out.print("Fuera del rango");
			}
		}

		if(tablero[fila][col] == 'B') {
			System.out.print("Has acertado!");
			tablero[fila][col] = 'T';
			return true;
		}else {
			System.out.print("Has fallado!");
			tablero[fila][col] = 'X';
			return false;
		}
	}
	
	public static boolean usarSonar(char[][] tablero, Scanner sc, boolean sonar) {
		if(sonar) {
			System.out.print("Sonar ya estaba usado");
			return false;
		}
		
		return false;
	}
}

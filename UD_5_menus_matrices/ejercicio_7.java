package UD_5_menus_matrices;
import java.util.Scanner;
import java.util.Random;

public class ejercicio_7 {
	public static void main(String[] args) {
		int opt, sem=4, dias=7;
        double[][] temp = new double[sem][dias];
        Scanner sc = new Scanner(System.in);

        do {
            mostrarMenu();
            opt = sc.nextInt();
            switch (opt) {
                case 1: cargarDatos(temp); break;
                case 2: modTemp(temp, sc); break;
                case 3: mostrarCalend(temp); break;
                case 4: calMediasSem(temp); break;
                case 5: detectarOlas(temp); break;
                case 6: System.out.println("¡Hasta luego!"); break;
                default: System.out.println("Opción inválida.");
            }
        } while (opt != 6);
        sc.close();
	}

    public static void mostrarMenu() {
    	System.out.print("1. Cargar datos de prueba aleatorios\n"
    			+ "2. Modificar la temperatura de un día y semana concretos\n"
    			+ "3. Mostrar el calendario térmico del mes\n"
    			+ "4. Calcular la temperatura media de cada semana\n"
    			+ "5. Detectar olas de calor\n"
    			+ "6. Salir\n"
    			+ "Elije una opción: ");
    }

    public static void cargarDatos(double[][] temp) {
    	Random rand = new Random();
    	for(int i=0; i<temp.length; i++){
    		for(int j=0; j<temp[i].length; j++) {
    			temp[i][j] = -5.0 + (38.0 -(-5.0))*rand.nextDouble();
    		}
    	}
    }
    
    public static void modTemp(double[][] temp, Scanner sc) {
        System.out.print("Ingresa el número de semana: ");
        int sem = sc.nextInt() - 1;
        System.out.print("Ingrese el día (1: Lunes ... 7: Domingo): ");
        int dia = sc.nextInt() - 1;

        if (sem >= 0 && sem < temp.length && dia >= 0 && dia < temp[0].length) {
            System.out.print("Ingresa la nueva temperatura (°C): ");
            double nuevaTemp = sc.nextDouble();
            temp[sem][dia] = nuevaTemp;
            System.out.println("Temperatura actualizada con éxito.");
        } else {
            System.out.println("Error: Semana o día fuera de rango.");
        }
    }

    public static void mostrarCalend(double[][] temp) {
    	System.out.println();
        for (int i = 0; i < temp.length; i++) {
            System.out.printf("Semana %-3d", (i + 1));
            for (int j = 0; j < temp[i].length; j++) {
                System.out.printf("%-12.1f", temp[i][j]);
            }
            System.out.println();
        }
        System.out.println();
    }
    
    public static void calMediasSem(double[][] temp) {
    	for (int i = 0; i < temp.length; i++) {
            double suma = 0;
            for (int j = 0; j < temp[i].length; j++) {
                suma += temp[i][j];
            }
            double media = suma / temp[i].length;
            System.out.println("Semana :" + (i + 1) + " media: " + media);
        }
    	System.out.println();
    }

    public static void detectarOlas(double[][] temp) {
    	int diasSeguidos = 0;
        double maxTempOla = 32.0;
        boolean ola = false;

        for (int i = 0; i < temp.length && !ola; i++) {
            for (int j = 0; j < temp[i].length; j++) {
                if (temp[i][j] > maxTempOla) {
                    diasSeguidos++;
                    if (diasSeguidos >= 3) {
                    	ola = true;
                    }
                } else {
                    diasSeguidos = 0;
                }
            }
        }

        if (ola) {
            System.out.println("¡ALERTA! Se detectó al menos una ola de calor (3 o más días consecutivos con más de 32 °C).");
        } else {
            System.out.println("No se han registrado olas de calor durante el mes.");
        }
        System.out.println();
    }
}
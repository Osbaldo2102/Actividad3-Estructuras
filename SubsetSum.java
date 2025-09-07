/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package subsetsum;
import java.util.Scanner;
/**
 *
 * @author osbaldorubiomorales
 */
public class SubsetSum {
     // Función recursiva que determina si existe un subconjunto que sume el objetivo
    public static boolean subsetSum(int[] conjunto, int n, int objetivo) {
        // Caso base: si el objetivo es 0, siempre existe (con el subconjunto vacío)
        if (objetivo == 0) {
            return true;
        }

        // Si ya no quedan elementos y el objetivo no es 0, no existe solución
        if (n == 0) {
            return false;
        }

        // Si el último elemento es mayor que el objetivo, no lo podemos incluir
        if (conjunto[n - 1] > objetivo) {
            return subsetSum(conjunto, n - 1, objetivo);
        }

        // Caso recursivo:
        // 1) Excluir el último elemento
        // 2) Incluir el último elemento y reducir el objetivo
        return subsetSum(conjunto, n - 1, objetivo) ||
               subsetSum(conjunto, n - 1, objetivo - conjunto[n - 1]);
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Pedir tamaño del conjunto
        System.out.print("¿Cuantos elementos tendra el conjunto?: ");
        int n = scanner.nextInt();
        
        // Crear arreglo y llenarlo
        int[] conjunto = new int[n];
        System.out.println("Introduce los elementos del conjunto, cada uno separado por un espacio:");
        for (int i = 0; i < n; i++) {
            conjunto[i] = scanner.nextInt();
        }
        
         // Pedir valor objetivo
        System.out.print("Introduce el valor objetivo: ");
        int objetivo = scanner.nextInt();

        // Verificar si existe subconjunto con suma objetivo
        if (subsetSum(conjunto, conjunto.length, objetivo)) {
            System.out.println("Sí existe un subconjunto con suma " + objetivo);
        } else {
            System.out.println("No existe un subconjunto con suma " + objetivo);
        }

        scanner.close();
    }
        
        
        

     
    
}

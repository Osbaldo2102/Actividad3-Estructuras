/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package fibonaccirecursiva;
import java.util.Scanner;
/**
 *
 * @author osbaldorubiomorales
 */
public class FibonacciRecursiva {
// Función recursiva que calcula el n-ésimo número de Fibonacci
    public static int fibonacci(int n) {
        // Casos base
        if (n == 0) {
            return 0; 
        } else if (n == 1) {
            return 1;
        }
        // Caso recursivo
        return fibonacci(n - 1) + fibonacci(n - 2);
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingresa la posicion que deseas calcular en la serie de fibonacci: ");
        int n = scanner.nextInt();
        
        System.out.println("El número de Fibonacci en la posición " + n + " es: " + fibonacci(n));
        
        scanner.close();
    }
    }
    


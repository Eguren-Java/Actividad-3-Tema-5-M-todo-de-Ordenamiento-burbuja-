import java.util.Scanner;
import java.util.Arrays; //  para el Arrays.toString que pide la tarea

public class Ordenamiento_Burbuja {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Pedir el tamaño 
        System.out.print("¿Cuantos numeros deseas ingresar?: ");
        int tamano = sc.nextInt();
        
        int[] lista = new int[tamano];
        
        // Llenar el arreglo con un ciclo for
        System.out.println("Ingresa los " + tamano + " numeros:");
        for (int i = 0; i < tamano; i++) {
            System.out.print("Dato " + (i + 1) + ": ");
            lista[i] = sc.nextInt();
        }
        
        // Metodo Burbuja 
        // Usamos la variable 'temporal' para hacer el intercambio
        for (int i = 0; i < lista.length; i++) {
            for (int j = 0; j < lista.length - 1; j++) {
                if (lista[j] > lista[j + 1]) {
                    int temporal = lista[j];
                    lista[j] = lista[j + 1];
                    lista[j + 1] = temporal;
                }
            }
        }
        
        // Mostrar el resultado final
        System.out.println("\n--- Arreglo Ordenado Ascendente ---");
        System.out.println(Arrays.toString(lista));
        
        sc.close(); // Para que no salga el subrayado amarillo 
    }
}
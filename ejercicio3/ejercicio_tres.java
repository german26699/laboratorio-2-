/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio3;

import java.util.Scanner;

/**
 *
 * @author CLIENTE
 */
public class ejercicio_tres {
     public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        // Pedir cantidad de empleados
        System.out.print("Ingrese la cantidad de empleados (N): ");
        int N = entrada.nextInt();

        // Arreglos
        int[] codigos = new int[N];
        String[] nombres = new String[N];

        // Ingreso de datos
        for (int i = 0; i < N; i++) {

            System.out.println("\nEmpleado " + (i + 1));

            System.out.print("Ingrese el codigo: ");
            codigos[i] = entrada.nextInt();

            entrada.nextLine(); // Limpiar buffer

            System.out.print("Ingrese el nombre: ");
            nombres[i] = entrada.nextLine();
        }

        // Buscar empleado
        int codigoBuscar;

        System.out.print("\nIngrese el codigo a buscar: ");
        codigoBuscar = entrada.nextInt();

        boolean encontrado = false;

        // Búsqueda secuencial
        for (int i = 0; i < N; i++) {

            if (codigos[i] == codigoBuscar) {

                System.out.println("El empleado es: " + nombres[i]);

                encontrado = true;
            }
        }

        // Si no existe
        if (encontrado == false) {

            System.out.println("Codigo no encontrado");
        }

    }

}
    


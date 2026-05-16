/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio2;

import java.util.Random;
import java.util.Scanner;


public class ejercicio_dos {
     public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);
        Random aleatorio = new Random();

        // Vector original de 20 elementos
        int vector[] = new int[20];

        // Segundo vector para posiciones impares
        int vectorImpar[] = new int[10];

        int numero;
        int contador = 0;

        // Llenar vector con números aleatorios
        System.out.println("VECTOR ORIGINAL");

        for (int i = 0; i < 20; i++) {

            vector[i] = aleatorio.nextInt(50) + 1;

            System.out.print(vector[i] + " ");
        }

        // a) Buscar número
        System.out.println("\n\nIngrese un numero a buscar:");
        numero = leer.nextInt();

        boolean encontrado = false;

        for (int i = 0; i < 20; i++) {

            if (vector[i] == numero) {

                System.out.println("El numero se encuentra en la posicion: " + i);

                encontrado = true;
            }
        }

        if (encontrado == false) {

            System.out.println("Numero no encontrado");
        }

        // b) Crear segundo vector con posiciones impares
        int j = 0;

        for (int i = 1; i < 20; i += 2) {

            vectorImpar[j] = vector[i];

            j++;
        }

        // Mostrar segundo vector
        System.out.println("\nVECTOR DE POSICIONES IMPARES");

        for (int i = 0; i < 10; i++) {

            System.out.print(vectorImpar[i] + " ");
        }

        // c) Contar mayores a 20
        for (int i = 0; i < 10; i++) {

            if (vectorImpar[i] > 20) {

                contador++;
            }
        }

        System.out.println("\n\nCantidad de numeros mayores a 20: " + contador);

    }

}
    


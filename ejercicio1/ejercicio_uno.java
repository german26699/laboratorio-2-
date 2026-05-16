/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio1;


import java.util.Scanner;

public class ejercicio_uno {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int n;

        // Pedir tamaño de los arreglos
        System.out.print("Ingrese la cantidad de estudiantes: ");
        n = teclado.nextInt();

        // Arreglos
        int matematica[] = new int[n];
        int ingles[] = new int[n];
        int ambas[] = new int[n];

        int contador = 0;

        // Ingreso de datos Matemática
        System.out.println("\n--- ESTUDIANTES REPROBADOS EN MATEMATICA ---");

        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese cedula " + (i + 1) + ": ");
            matematica[i] = teclado.nextInt();
        }

        // Ingreso de datos Inglés
        System.out.println("\n--- ESTUDIANTES REPROBADOS EN INGLES ---");

        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese cedula " + (i + 1) + ": ");
            ingles[i] = teclado.nextInt();
        }

        // Comparar arreglos
        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {

                if (matematica[i] == ingles[j]) {

                    ambas[contador] = matematica[i];
                    contador++;
                }
            }
        }

        // Mostrar arreglo Matemática
        System.out.println("\nVECTOR MATEMATICA");

        for (int i = 0; i < n; i++) {
            System.out.println(matematica[i]);
        }

        // Mostrar arreglo Inglés
        System.out.println("\nVECTOR INGLES");

        for (int i = 0; i < n; i++) {
            System.out.println(ingles[i]);
        }

        // Mostrar arreglo Ambas
        System.out.println("\nESTUDIANTES QUE REPROBARON AMBAS MATERIAS");

        for (int i = 0; i < contador; i++) {
            System.out.println(ambas[i]);
        }

    }

}
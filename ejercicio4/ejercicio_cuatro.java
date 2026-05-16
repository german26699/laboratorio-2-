/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio4;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author CLIENTE
 */
public class ejercicio_cuatro {
     public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        Random aleatorio = new Random();

        // Pedir dimensiones
        System.out.print("Ingrese el numero de filas (M): ");
        int M = entrada.nextInt();

        System.out.print("Ingrese el numero de columnas (N): ");
        int N = entrada.nextInt();

        // Crear matrices
        int matriz1[][] = new int[M][N];
        int matriz2[][] = new int[M][N];
        int resultado[][] = new int[M][N];

        // Llenar matrices aleatoriamente
        for (int i = 0; i < M; i++) {

            for (int j = 0; j < N; j++) {

                matriz1[i][j] = aleatorio.nextInt(10) + 1;
                matriz2[i][j] = aleatorio.nextInt(10) + 1;
            }
        }

        // Mostrar matrices
        System.out.println("\nMATRIZ 1");

        for (int i = 0; i < M; i++) {

            for (int j = 0; j < N; j++) {

                System.out.print(matriz1[i][j] + " ");
            }

            System.out.println();
        }

        System.out.println("\nMATRIZ 2");

        for (int i = 0; i < M; i++) {

            for (int j = 0; j < N; j++) {

                System.out.print(matriz2[i][j] + " ");
            }

            System.out.println();
        }

        // Menu
        System.out.println("\nMENU");
        System.out.println("1. Sumar matrices");
        System.out.println("2. Restar matrices");
        System.out.println("3. Multiplicar matrices");
        System.out.println("4. Trasponer matriz 1");

        System.out.print("Seleccione una opcion: ");
        int opcion = entrada.nextInt();

        switch (opcion) {

            case 1:

                // SUMA
                for (int i = 0; i < M; i++) {

                    for (int j = 0; j < N; j++) {

                        resultado[i][j] = matriz1[i][j] + matriz2[i][j];
                    }
                }

                System.out.println("\nRESULTADO DE LA SUMA");

                for (int i = 0; i < M; i++) {

                    for (int j = 0; j < N; j++) {

                        System.out.print(resultado[i][j] + " ");
                    }

                    System.out.println();
                }

                break;

            case 2:

                // RESTA
                for (int i = 0; i < M; i++) {

                    for (int j = 0; j < N; j++) {

                        resultado[i][j] = matriz1[i][j] - matriz2[i][j];
                    }
                }

                System.out.println("\nRESULTADO DE LA RESTA");

                for (int i = 0; i < M; i++) {

                    for (int j = 0; j < N; j++) {

                        System.out.print(resultado[i][j] + " ");
                    }

                    System.out.println();
                }

                break;

            case 3:

                // MULTIPLICACION
                for (int i = 0; i < M; i++) {

                    for (int j = 0; j < N; j++) {

                        resultado[i][j] = matriz1[i][j] * matriz2[i][j];
                    }
                }

                System.out.println("\nRESULTADO DE LA MULTIPLICACION");

                for (int i = 0; i < M; i++) {

                    for (int j = 0; j < N; j++) {

                        System.out.print(resultado[i][j] + " ");
                    }

                    System.out.println();
                }

                break;

            case 4:

                // TRANSPUESTA
                System.out.println("\nMATRIZ TRANSPUESTA");

                for (int i = 0; i < N; i++) {

                    for (int j = 0; j < M; j++) {

                        System.out.print(matriz1[j][i] + " ");
                    }

                    System.out.println();
                }

                break;

            default:

                System.out.println("Opcion incorrecta");
        }

    }

}


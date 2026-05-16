/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio6;

import java.util.Scanner;

/**
 *
 * @author CLIENTE
 */
public class ejercicio_seis {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int N, M;

        // INGRESO DE DATOS
        System.out.print("Ingrese numero de vendedores: ");
        N = sc.nextInt();

        System.out.print("Ingrese número de años: ");
        M = sc.nextInt();

        // MATRIZ
        double ventas[][] = new double[N][M];

        // INGRESAR DATOS EN LA MATRIZ
        System.out.println("\n--- INGRESO DE VENTAS ---");

        for (int i = 0; i < N; i++) {

            for (int j = 0; j < M; j++) {

                System.out.print("Venta del vendedor "
                        + (i + 1)
                        + " en el año "
                        + (j + 1)
                        + ": ");

                ventas[i][j] = sc.nextDouble();
            }
        }

        // a) TOTAL DE VENTAS POR CADA VENDEDOR
        System.out.println("\n--- TOTAL POR VENDEDOR ---");

        for (int i = 0; i < N; i++) {

            double totalVendedor = 0;

            for (int j = 0; j < M; j++) {

                totalVendedor =
                        totalVendedor + ventas[i][j];
            }

            System.out.println("Vendedor "
                    + (i + 1)
                    + ": $"
                    + totalVendedor);
        }

        // b) TOTAL DE VENTAS POR CADA AÑO
        System.out.println("\n--- TOTAL POR AÑO ---");

        for (int j = 0; j < M; j++) {

            double totalAnio = 0;

            for (int i = 0; i < N; i++) {

                totalAnio =
                        totalAnio + ventas[i][j];
            }

            System.out.println("Año "
                    + (j + 1)
                    + ": $"
                    + totalAnio);
        }

        // c) TOTAL GENERAL DE LA EMPRESA
        double totalEmpresa = 0;

        for (int i = 0; i < N; i++) {

            for (int j = 0; j < M; j++) {

                totalEmpresa =
                        totalEmpresa + ventas[i][j];
            }
        }

        System.out.println("\n--- TOTAL GENERAL EMPRESA ---");
        System.out.println("Total: $" + totalEmpresa);

        sc.close();
    }
}
    


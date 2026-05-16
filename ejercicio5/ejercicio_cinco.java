/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio5;

import java.util.Scanner;


public class ejercicio_cinco {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int N, M;

        // Ingreso de cantidad de artículos y sucursales
        System.out.print("Ingrese numero de articulos: ");
        N = sc.nextInt();

        System.out.print("Ingrese numero de sucursales: ");
        M = sc.nextInt();

        // Matrices
        double[][] precio = new double[N][M];
        int[][] cantidad = new int[N][M];

        // Ingreso de precios
        System.out.println("\n--- INGRESO DE PRECIOS ---");

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {

                System.out.print("Precio del articulo "
                        + (i + 1) + " en sucursal "
                        + (j + 1) + ": ");

                precio[i][j] = sc.nextDouble();
            }
        }

        // Ingreso de cantidades vendidas
        System.out.println("\n--- INGRESO DE CANTIDADES VENDIDAS ---");

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {

                System.out.print("Cantidad vendida del articulo "
                        + (i + 1) + " en sucursal "
                        + (j + 1) + ": ");

                cantidad[i][j] = sc.nextInt();
            }
        }

        // TOTAL DE VENTAS POR ARTÍCULO
        System.out.println("\n--- TOTAL DE VENTAS POR ARTICULO ---");

        for (int i = 0; i < N; i++) {

            double totalArticulo = 0;

            for (int j = 0; j < M; j++) {

                totalArticulo = totalArticulo +
                        (precio[i][j] * cantidad[i][j]);
            }

            System.out.println("Articulo " + (i + 1)
                    + ": $" + totalArticulo);
        }

        // TOTAL DE VENTAS POR SUCURSAL
        System.out.println("\n--- TOTAL DE VENTAS POR SUCURSAL ---");

        for (int j = 0; j < M; j++) {

            double totalSucursal = 0;

            for (int i = 0; i < N; i++) {

                totalSucursal = totalSucursal +
                        (precio[i][j] * cantidad[i][j]);
            }

            System.out.println("Sucursal " + (j + 1)
                    + ": $" + totalSucursal);
        }

        sc.close();
    }

}

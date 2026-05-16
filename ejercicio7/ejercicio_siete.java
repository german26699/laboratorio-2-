/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio7;

import java.util.Scanner;

/**
 *
 * @author CLIENTE
 */
public class ejercicio_siete {
      public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int N;

        System.out.print("Ingrese cantidad de estudiantes: ");
        N = sc.nextInt();

        // Matriz de notas
        double notas[][] = new double[N][8];

        // Vector para códigos
        int codigo[] = new int[N];

        // Para promedios estudiantes
        double promedioEstudiante[] = new double[N];

        // Para promedios materias
        double promedioMateria[] = new double[8];

        // Aprobados y reprobados
        int aprobados[] = new int[8];
        int reprobados[] = new int[8];

        

        for (int i = 0; i < N; i++) {

            System.out.print("\nIngrese codigo del estudiante " + (i + 1) + ": ");
            codigo[i] = sc.nextInt();

            double suma = 0;

            for (int j = 0; j < 8; j++) {

                System.out.print("Ingrese nota de la materia " + (j + 1) + ": ");
                notas[i][j] = sc.nextDouble();

                suma += notas[i][j];

                // Sumar para promedio de materia
                promedioMateria[j] += notas[i][j];

                // Verificar aprobados y reprobados
                if (notas[i][j] >= 7) {
                    aprobados[j]++;
                } else {
                    reprobados[j]++;
                }
            }

            // Promedio estudiante
            promedioEstudiante[i] = suma / 8;
        }


        for (int j = 0; j < 8; j++) {
            promedioMateria[j] = promedioMateria[j] / N;
        }

   

        double mayor = promedioEstudiante[0];
        int posicion = 0;

        for (int i = 1; i < N; i++) {

            if (promedioEstudiante[i] > mayor) {
                mayor = promedioEstudiante[i];
                posicion = i;
            }
        }

 

        System.out.println("\n========= PROMEDIO POR ESTUDIANTE =========");

        for (int i = 0; i < N; i++) {

            System.out.println("Estudiante Codigo "
                    + codigo[i]
                    + " -> Promedio: "
                    + promedioEstudiante[i]);
        }

        System.out.println("\n========= PROMEDIO POR MATERIA =========");

        for (int j = 0; j < 8; j++) {

            System.out.println("Materia "
                    + (j + 1)
                    + " -> Promedio: "
                    + promedioMateria[j]);
        }

        System.out.println("\n========= MEJOR ESTUDIANTE =========");

        System.out.println("Código del estudiante: " + codigo[posicion]);
        System.out.println("Promedio mayor: " + mayor);

        System.out.println("\n========= APROBADOS POR MATERIA =========");

        for (int j = 0; j < 8; j++) {

            System.out.println("Materia "
                    + (j + 1)
                    + " -> Aprobados: "
                    + aprobados[j]);
        }

        System.out.println("\n========= REPROBADOS POR MATERIA =========");

        for (int j = 0; j < 8; j++) {

            System.out.println("Materia "
                    + (j + 1)
                    + " -> Reprobados: "
                    + reprobados[j]);
        }

    }
}


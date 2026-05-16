/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio8;

import java.util.Scanner;

/**
 *
 * @author CLIENTE
 */
public class Principal {
   
public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        ServiciosEficiencia servicio = new ServiciosEficiencia();

        System.out.println("=== SISTEMA DE CALCULO DE EFICIENCIA ===");

        // 1. Cantidad de operarios
        System.out.print("Ingrese la cantidad de operarios: ");
        int N = entrada.nextInt();

        // Creamos arreglo para guardar a todos los operarios
        Operario[] listaOperarios = new Operario[N];

        // 2. Ingresar datos de cada operario
        for (int i = 0; i < N; i++) {
            System.out.println("\n--- Operario " + (i + 1) + " ---");
            System.out.print("Horas de ausencia: ");
            double ausencia = entrada.nextDouble();
            System.out.print("Cantidad de pupitres defectuosos: ");
            int defectuosos = entrada.nextInt();
            System.out.print("Cantidad de pupitres producidos: ");
            int producidos = entrada.nextInt();

            // Guardamos el objeto en la lista
            listaOperarios[i] = new Operario(ausencia, defectuosos, producidos);
        }

        // 3. Procesar y mostrar resultados
        System.out.println("\n===== RESULTADOS FINALES =====");
        for (int i = 0; i < N; i++) {
            int grado = servicio.calcularGrado(listaOperarios[i]);
            System.out.printf("Operario %d → Grado de eficiencia: %d%n", (i+1), grado);
        }

        entrada.close();
    }
}
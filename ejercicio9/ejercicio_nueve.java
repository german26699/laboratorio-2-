/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio9;

import java.util.Scanner;

/**
 *
 * @author CLIENTE
 */
public class ejercicio_nueve {
   public static void main(String[]args){
            Scanner gc = new Scanner(System.in);
            Inventario inventario = new Inventario();
            int opcion;
            do{
                System.out.println("\n----Farmacia----");
                System.out.println("1. Registar medicamento");
                System.out.println("2. Mostrar bajo stock minimo");
                System.out.println("3. Calcular valor total");
                System.out.println("4. Vender medicamento");
                System.out.println("5. Mostrar resporte");
                System.out.println("6. Salir");
                
                System.out.println("Ingrese opcion:");
                opcion = gc.nextInt();
                
                gc.nextLine();
                switch (opcion){
                    case 1:
                        System.out.print("nombre: ");
                        String nombre = gc.nextLine();
                        
                        System.out.print("Stock actual: ");
                        int stockActual = gc.nextInt();
                        
                        System.out.print("Stock minimo: ");
                        int stockMinimo = gc.nextInt();
                        
                        System.out.print("Precio unitario: ");
                        double precio = gc.nextDouble();
                        
                        Medicamento m = new Medicamento(nombre, stockActual, stockMinimo, precio);
                        inventario.registrarMedicamento(m);
                        break;
                    case 2: 
                        inventario.mostrarBajoMinimo();
                        break;
                    case 3:
                        inventario.calcularValorTotal();
                        break;
                    case 4:
                        System.out.print("Nombre medicamento: ");
                        String nom = gc.nextLine();
                        
                        System.out.print("Cantidad vendida: ");
                        int cantidad = gc.nextInt();
                        
                        inventario.venderMedicamentos(nom, cantidad);
                        
                        break;
                    case 5: 
                        inventario.mostrarReporte();
                        break;
                    case 6: 
                        System.out.println("Programa finalizado.");
                        break;
                        default:
                           System.out.println("Opcion incorecta. ");
                       
                }
                
                
            } while (opcion !=6);
            
            gc.close();
        }
}
 


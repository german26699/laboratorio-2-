/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio10;

import java.util.Scanner;

/**
 *
 * @author CLIENTE
 */
public class ejercicio_diez {
     public static void main(String[] args){
        Scanner gc = new Scanner(System.in);
        Restaurante restaurante = new Restaurante();
        int opcion;
        
        do{
            System.out.println("\n====MENU===");
            System.out.println("1. Registrar pedido");
            System.out.println("2. Mostrar pedidos");
            System.out.println("3. Mostrar ingreso total");
            System.out.println("4. Pedido de mayor valor");
            System.out.println("5. Salir");
            System.out.println("Ingrese opcion: ");
            opcion = gc.nextInt();
            gc.nextLine();
            switch(opcion){
                case 1:
                System.out.print("Nombre del cliente: ");
                String cliente = gc.nextLine();
                
                System.out.print("Plato solicitado: ");
                String plato = gc.nextLine();
                
                System.out.print("Cantidad: ");
                int cantidad = gc.nextInt();
                
                System.out.print("Precio unitario: ");
                double precio = gc.nextDouble();
                
                Pedido pedido = new Pedido(cliente, plato, cantidad, precio);
                restaurante.agregarPedido(pedido);
                System.out.println("Pedido registrado correctamente.");
                break;
                
                case 2:
                    restaurante.mostrarPedidos();
                    break;  
                case 3:
                    System.out.println("Ingreso total: $" + restaurante.calcularIngresoTotal());
                    break;
                case 4:
                    Pedido mayor = restaurante.pedidoMayorValor();
                    if(mayor != null){
                        System.out.println("\nPedido de mayor valor: ");
                        System.out.println(mayor);
                    }else {
                        System.out.println("No exiten pedidos.");
                    }
                    break;
                case 5:
                    System.out.println ("programa finalizado. ");
                    break;
                default:
                    System.out.println("Opcion incorrecta.");
            
        }
            
        } while (opcion !=5);
        gc.close(); 
        
    }
}



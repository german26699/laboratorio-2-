/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio10;

import java.util.ArrayList;

/**
 *
 * @author CLIENTE
 */
public class Restaurante {
   
    private final ArrayList<Pedido> listaPedidos;
    public Restaurante(){
        listaPedidos = new ArrayList<>();
        
    }
    //Registrar pedido
    public void agregarPedido(Pedido pedido){
        listaPedidos.add(pedido);
        
    }
    //Mostrar pedidos
    public void mostrarPedidos(){
        if (listaPedidos.isEmpty()){
            System.out.println("No existen pedidos.");
        }else{
            for (Pedido p : listaPedidos){
                System.out.println("----------------");
                System.out.println(p);
            }
        }
    }
    //Calcular ingreso total
    public double calcularIngresoTotal(){
        double total = 0;
        for (Pedido p : listaPedidos){
            total += p.calcularTotal();
            
        }
        return total;
    } 
    
    //Pedido de mayor valor 
    public Pedido pedidoMayorValor(){
        if (listaPedidos.isEmpty()){
            return null;
        }
        Pedido mayor = listaPedidos.get(0);
        for (Pedido p : listaPedidos){
            if(p.calcularTotal() > mayor.calcularTotal()){
                mayor = p;
            }
        }
        return mayor;
    }
}



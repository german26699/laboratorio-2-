/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio9;

/**
 *
 * @author CLIENTE
 */
public class Medicamento {
        //Atributos
    String nombre;
    int stockActual;
    int stockMinimo;
    double precioUnitario;
    
    //Constructor 
    public  Medicamento (String nombre, int stockActual, int stockMinimo, double precioUnitario){
        
        this.nombre = nombre;
        this.stockActual = stockActual;
        this.stockMinimo = stockMinimo;
        this.precioUnitario = precioUnitario;
        
    }
    // Método para mostrar datos 
    public void mostrarDatos(){
        System.out.println("Nombre: " + nombre);
        System.out.println("Stock actual: " + stockActual);
        System.out.println("Stock minimo: " + stockMinimo);
        System.out.println("Precio unitario: " + precioUnitario);
    }
}

    


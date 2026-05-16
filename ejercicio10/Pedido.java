/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio10;

/**
 *
 * @author CLIENTE
 */
public class Pedido {
     private String cliente;
    private String plato;
    private int cantidad;
    private double precioUnitario;
    
    public Pedido(String cliente, String plato, int cantidad, double precioUnitario){
        this.cliente = cliente;
        this.plato = plato;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        
    }
    //Metodo para calcular subtotal
    public double calcularTotal(){
        double total = cantidad * precioUnitario;
        
        //Descuento del 10 % 
        if (total > 50){
            total = total - (total * 0.10);
            
        }
        return total;
    }
    //Getters
    public String getCliente(){
        return cliente;
    }
    public int getCantidad(){
        return cantidad;
    }
    public double getPrecioUnitario(){
        return precioUnitario;
    }
   @Override
    public String toString(){
        return "Cliente: " + cliente +
                "\nPlato " + plato +
                "\nCantidad " + cantidad +
                "\nPrecio Unitario: $" + precioUnitario +
                "\nTotal: $" + calcularTotal();
        
    }    
}
    


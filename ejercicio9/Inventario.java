/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio9;

import java.util.ArrayList;

/**
 *
 * @author CLIENTE
 */
public class Inventario {
       //Lista de medicamentos 
    ArrayList<Medicamento> listaMedicamentos = new ArrayList<>();

    //Metodo para registrar medicamento 
    public void registrarMedicamento(Medicamento m) {
        listaMedicamentos.add(m);
        System.out.println("Medicamento registrado correctamente. ");
    }

    //Mostar medicamentos bajo stock minimo 
    public void mostrarBajoMinimo() {
        System.out.println("\nMEDICAMENTOS BAJOS STOCK MINIMO");
        for (Medicamento m : listaMedicamentos) {
            if (m.stockActual < m.stockMinimo) {

                m.mostrarDatos();
                System.out.println("---------------");
            }

        }
    }

    //Calcilar valor total del inventario 
    public void calcularValorTotal() {
        double total = 0;
        for (Medicamento m : listaMedicamentos) {
            total = total + (m.stockActual * m.precioUnitario);
        }
        System.out.println("valor total del inventario: $" + total);
    }

    //Actualizar stock despues de venta
    public void venderMedicamentos(String nombre, int cantidad) {
        for (Medicamento m : listaMedicamentos) {
            if (m.nombre.equalsIgnoreCase(nombre)) {
                if (m.stockActual >= cantidad) {
                    m.stockActual = m.stockActual - cantidad;

                    System.out.println("Venta realizada. ");
                    System.out.println("Nuevo stock" + m.stockActual);
                } else {
                    System.out.println("No hay suficiente stock.");
                }
                return;
            }
        }
        System.out.println("Medicamento no encontrado.");
    }
    //Mostrar resporte general
    public void mostrarReporte(){
        System.out.println("\nREPORTE GENERAL");
        for (Medicamento m : listaMedicamentos){
            
            m.mostrarDatos();
            System.out.println("------------");
            
        }
    }

}


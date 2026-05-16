/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio8;

/**
 *
 * @author CLIENTE
 */
public class Operario {
    // Atributos
    private double ausenciaHoras;
    private int pupitresDefectuosos;
    private int pupitresProducidos;

    // Constructor: Se usa para crear un operario con sus datos
    public Operario(double ausenciaHoras, int pupitresDefectuosos, int pupitresProducidos) {
        this.ausenciaHoras = ausenciaHoras;
        this.pupitresDefectuosos = pupitresDefectuosos;
        this.pupitresProducidos = pupitresProducidos;
    }

    // --- GETTERS --- 
    // (Sirven para que otras clases puedan leer los datos)
    public double getAusenciaHoras() {
        return ausenciaHoras;
    }

    public int getPupitresDefectuosos() {
        return pupitresDefectuosos;
    }

    public int getPupitresProducidos() {
        return pupitresProducidos;
    }
}


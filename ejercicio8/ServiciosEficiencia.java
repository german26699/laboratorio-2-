/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio8;

/**
 *
 * @author CLIENTE
 */
public class ServiciosEficiencia {
    // Método que recibe un operario y devuelve su grado de eficiencia
    public int calcularGrado(Operario op) {

        // 1. Evaluamos cada condición
        boolean cumpleA = op.getAusenciaHoras() <= 3;
        boolean cumpleB = op.getPupitresDefectuosos() < 300;
        boolean cumpleC = op.getPupitresProducidos() > 10000;

        // 2. Asignamos grado según las reglas
        if (!cumpleA && !cumpleB && !cumpleC) {
            return 5; // Ninguna
        } else if (cumpleA && !cumpleB && !cumpleC) {
            return 7; // Solo A
        } else if (!cumpleA && cumpleB && !cumpleC) {
            return 8; // Solo B
        } else if (!cumpleA && !cumpleB && cumpleC) {
            return 9; // Solo C
        } else if (cumpleA && cumpleB && !cumpleC) {
            return 12; // A y B
        } else if (cumpleA && !cumpleB && cumpleC) {
            return 13; // A y C
        } else if (!cumpleA && cumpleB && cumpleC) {
            return 15; // B y C
        } else if (cumpleA && cumpleB && cumpleC) {
            return 20; // Todas
        }

        return 0; // Por seguridad (nunca debería llegar aquí)
    }

}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Notamodelo;

/**
 *
 * @author usuario
 */
public class Notamodelo {
    private int nota;

    // Getter
    public int getNota() {
        return nota;
    }

    // Setter
    public void setNota(int nota) {
        this.nota = nota;
    }

    // Método para evaluar la nota
    public String evaluarNota() {
        if (nota >= 0 && nota <= 4) {
            return "INSUFICIENTE";
        }
        else if (nota == 5) {
            return "SUFICIENTE";
        } 
        else if (nota >= 6 && nota <= 7) {
            return "BIEN";
        } 
        else if (nota >= 8 && nota <= 10) {
            return "EXCELENTE";
        } 
        else {
            return "ERROR";
        }
    }
    
}

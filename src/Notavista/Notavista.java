/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Notavista;
import java.util.Scanner;
/**
 *
 * @author usuario
 */
public class Notavista {

    private Scanner scanner = new Scanner(System.in);

    public int pedirNota() {
        System.out.print("Ingrese una nota (0 a 10): ");
        return scanner.nextInt();
    }

    public void mostrarResultado(String resultado) {
        System.out.println("Resultado: " + resultado);
    }
}



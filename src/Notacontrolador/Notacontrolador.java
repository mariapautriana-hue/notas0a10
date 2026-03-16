/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Notacontrolador;

/**
 *
 * @author usuario
 */
import Notavista.Notavista;
import Notamodelo.Notamodelo;

public class Notacontrolador {

    public static void main(String[] args) {

        Notamodelo Notamodelo = new Notamodelo();
        Notavista Notavista = new Notavista();

        int nota = Notavista.pedirNota();
        Notamodelo.setNota(nota);

        String resultado = Notamodelo.evaluarNota();
        Notavista.mostrarResultado(resultado);
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.electrisidad.ct.seccio5;

import java.util.Scanner;

/**
 *
 * @author cr430
 */
public class EvaluacionDeExamen {
    public static void main(String[] args) {

        double promedio;
        int diasDeAusencia;
        boolean Exento = false; 

        Scanner reader = new Scanner(System.in);
        System.out.println("Para determinar si exentaras el examen responde las siguientes preguntas: ");
        System.out.println("¿Cual es tu promedio en la clase?");
        promedio = reader.nextDouble();

        System.out.println("¿Cuantas clases has faltado?");
        diasDeAusencia = reader.nextInt();

        if ( (promedio >= 90 && diasDeAusencia <= 3) || (promedio >= 80 && diasDeAusencia == 0) ) {
            Exento = true;
        }
        if (Exento) { 
            System.out.println("Felicidades Estas exento del examen final :)");
        } else { 
            System.out.println("No exentaste el examen final");
        }
        
        reader.close(); 
    }
}


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.frutas;
import java.util.ArrayList;
import java.util.HashSet;
/**
 *
 * @author paus7
 */
public class ConjuntoEliminar {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        ArrayList<String> nombres = new ArrayList<>();
        
        nombres.add("Mango");
        nombres.add("Achotillo");
        nombres.add("Banano");
        nombres.add("Uva de monte");
        nombres.add("Mango");
        nombres.add("Uva verde");
        
        HashSet<String> unicos = new HashSet<>(nombres);
        
        System.out.println(unicos);
        
    }
    
}

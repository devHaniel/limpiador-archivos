/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package org.yourcompany.yourproject;

import java.util.List;

import org.yourcompany.yourproject.validaciones.EmailValidator;
import org.yourcompany.yourproject.validaciones.IntegerValidator;
import org.yourcompany.yourproject.validaciones.StringValidator;

/**
 *
 * @author haniel
 */
public class Consolacsv {

    public static void main(String[] args) {

        List<ColumnConfig> configs = List.of(
            new ColumnConfig(0, ColumnType.STRING, new StringValidator(), true, null, null),
            new ColumnConfig(1, ColumnType.INTEGER, new IntegerValidator(), true, 18, 99),
            new ColumnConfig(2, ColumnType.EMAIL, new EmailValidator(), true, null, null)
        );

        Procesar p = new Procesar("/home/haniel/Documents/JAVA/consolacsv/prueba.csv", configs);
        p.procesar();   // lee y valida
        // p.escribir();   // genera *_procesado.csv

        // System.out.println("Filas falladas: ");

        System.out.println(p.previsualizacion());

    }
    
}

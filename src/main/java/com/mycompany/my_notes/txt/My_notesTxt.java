/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.my_notes.txt;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
/**
 *
 * @author tech
 */
public class My_notesTxt {

    public static void main(String[] args) {
        // 1. Escritura de archivo de texto
        try {
            FileWriter writer = new FileWriter("my_notes.txt");
            writer.write("Hoy estoy practicando Java con archivos.\n");
            writer.write("Estoy aprendiendo a escribir y leer archivos de texto.\n");
            writer.write("Es importante cerrar los archivos después de usarlos.\n");
            writer.close(); // cierre del archivo de escritura
            System.out.println("Archivo my_notes.txt creado y escrito correctamente.\n");
        } catch (IOException e) {
            System.out.println("Error al escribir en el archivo: " + e.getMessage());
        }

        // 2. Lectura de archivo de texto
        try {
            FileReader fileReader = new FileReader("my_notes.txt");
            BufferedReader bufferedReader = new BufferedReader(fileReader);

            String linea;
            System.out.println("Contenido del archivo my_notes.txt:");
            while ((linea = bufferedReader.readLine()) != null) {
                System.out.println(linea);
            }

            bufferedReader.close(); // cierre del archivo de lectura
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }   
    }
}

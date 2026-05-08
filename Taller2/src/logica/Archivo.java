package logica;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Archivo {

   
    public static ArrayList<String> leerArchivo(String nombreArchivo) {
        ArrayList<String> lineas = new ArrayList<>();
        
        try {
            File archivo = new File(nombreArchivo);
            Scanner lector = new Scanner(archivo);

            while (lector.hasNextLine()) {
                lineas.add(lector.nextLine());
            }
            
            lector.close();
            System.out.println("✓ Archivo " + nombreArchivo + " cargado exitosamente");

        } catch (FileNotFoundException e) {
            System.out.println("✗ Error: No se encontró el archivo " + nombreArchivo);
        }
        
        return lineas;
    }

    
    public static String leerArchivoCompleto(String nombreArchivo) {
        StringBuilder contenido = new StringBuilder();
        
        try {
            File archivo = new File(nombreArchivo);
            Scanner lector = new Scanner(archivo);

            while (lector.hasNextLine()) {
                contenido.append(lector.nextLine()).append("\n");
            }
            
            lector.close();

        } catch (FileNotFoundException e) {
            System.out.println("✗ Error: No se encontró el archivo " + nombreArchivo);
        }
        
        return contenido.toString();
    }

    
    public static ArrayList<String[]> leerArchivoDelimitado(String nombreArchivo, String delimitador) {
        ArrayList<String[]> datos = new ArrayList<>();
        
        try {
            File archivo = new File(nombreArchivo);
            Scanner lector = new Scanner(archivo);

            while (lector.hasNextLine()) {
                String linea = lector.nextLine();
                String[] campos = linea.split(delimitador);
                datos.add(campos);
            }
            
            lector.close();

        } catch (FileNotFoundException e) {
            System.out.println("✗ Error: No se encontró el archivo " + nombreArchivo);
        }
        
        return datos;
    }
}
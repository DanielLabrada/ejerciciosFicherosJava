/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicios.ficheros;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

/**
 *
 * @author Usuario
 */

public class EjerciciosFicheros {

    public static void listarContenido(String ruta, String ext) {
        File carpeta = new File(ruta);

        if (carpeta.isDirectory()) {
            File[] archivos = carpeta.listFiles((dir, name) -> name.toLowerCase().endsWith("." + ext.toLowerCase()));

            if (archivos != null) {
                for (File f : archivos) {
                    System.out.println("Archivo: " + f.getName());
                }
            } else {
                System.out.println("No se han encontrado archivos con la extensión espec.");
            }
        } else {
            System.out.println("Ruta no válida");
        }

    }

    public static void crearNarchivos(int numArchivos, String ruta) {

        for (int i = 1; i <= numArchivos; i++) {
            String nombre = ruta + "/nombre(" + i + ").txt";
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(nombre))) {
                writer.write("este es el fichero nombre(" + i + ").txt");
                writer.close();

            } catch (Exception e) {
                System.out.println("Error al crear archivo" + nombre);
            }

        }
    }

    public static void buscarYContarPalabra(String nombreArchivo, String palabra) {
        int contador = 0;
        try {
            BufferedReader br = new BufferedReader(new FileReader(nombreArchivo));
            Scanner sc = new Scanner(br);
            while (sc.hasNextLine()) {
                String[] palabLinea = sc.nextLine().split("\\s+");
                for (String p : palabLinea) {
                    if (p.equals(palabra)) {
                        contador++;
                    }
                }
            }
            sc.close();
        } catch (FileNotFoundException e) {
            System.out.println("Error al leer el archivo " + e.getMessage());
        }
        System.out.println("La palabra " + palabra + " aparece " + contador + " veces");
    }

    public static void eliminarPalabras(String nombreArchivo, String palabra) throws IOException {
        
        try{
            File fichero = new File(nombreArchivo);
            if (!fichero.exists() || !fichero.isFile()){
                throw new FileNotFoundException();
            }
           BufferedReader br = new BufferedReader(new FileReader(nombreArchivo));
           Scanner sc = new Scanner(br);
           String nombreArchivoNuevo = nombreArchivo.replace(".txt", "_3.txt");
           BufferedWriter bw = new BufferedWriter(new FileWriter(nombreArchivoNuevo, true));
           
           String linea;
           while(sc.hasNextLine()){
                linea = sc.nextLine().replaceAll(" "+ palabra + " ", " ");
           bw.write(linea);
           }
           sc.close();
           bw.close();
           }catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void main(String[] args) throws IOException {
        String ruta = ".";
        String ext = "txt";
        String palabra = "es";
        String archivo = "prueba.txt";
        int numArchivos;
       eliminarPalabras(archivo, palabra);

    }

}

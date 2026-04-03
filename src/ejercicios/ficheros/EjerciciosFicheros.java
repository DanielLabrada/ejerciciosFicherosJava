/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicios.ficheros;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;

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
            try(BufferedWriter writer = new BufferedWriter(new FileWriter(nombre))){
                writer.write("este es el fichero nombre(" + i+").txt"); 
                writer.close();

            }catch(Exception e){
                System.out.println("Error al crear archivo"+ nombre);
            }

        }
    }

    public static void buscarPalabra(String nombreArchivo, String palabra){
        
    }
    
    public static void main(String[] args) {
        String ruta = ".";
        String ext = "txt";
        int numArchivos;
        crearNarchivos(6, ruta);
        listarContenido(ruta, ext);

    }

}

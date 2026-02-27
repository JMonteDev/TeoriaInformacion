/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Utilidades;


import java.io.*;
import java.text.DecimalFormat;
import java.util.logging.Level;
import java.util.logging.Logger;



public class ManipulacionArchivos {
    
    public double longitud(File archivo){
        DecimalFormat df = new DecimalFormat("#.00");
        double longitud = archivo.length();
        System.out.println("Longiutd de archivo -> " + df.format(longitud / 1000000) + " mb");
        return longitud;
    }
    
    public byte[] leerArchivo(File archivo){
        byte[] bytes = null;
        try {
            int cantBytes = (int)longitud(archivo);
            try (FileInputStream lectura = new FileInputStream(archivo)) {
                bytes = new byte[cantBytes];/*
                int i=0;    
                while((i=lectura.read())!=-1){    
                    System.out.print("char -> " + (char)i + " ---   ");   
                    System.out.print("int -> " + i + "\n");  
                }    */
                lectura.read(bytes);
                //System.out.println("LECTURA de archivo -> " + lectura.read(bytes));
                lectura.close();
            }
        } catch (IOException ex) {
            Logger.getLogger(ManipulacionArchivos.class.getName()).log(Level.SEVERE, null, ex);
        }   
        return bytes;
    }
    
    public void escribirArchivos(File archivo, byte[] bytes){
        try {
            try (FileOutputStream escritura = new FileOutputStream(archivo)) {
                escritura.write(bytes);
                escritura.close();
            }
        } catch (IOException ex) {
            Logger.getLogger(ManipulacionArchivos.class.getName()).log(Level.SEVERE, null, ex);
        }   
    }
    
    public void escribirArbolArchivos(File archivo, byte[] bytes){
        try {
            try (FileOutputStream escritura = new FileOutputStream(archivo)) {
                escritura.write(bytes);
                escritura.close();
            }
        } catch (IOException ex) {
            Logger.getLogger(ManipulacionArchivos.class.getName()).log(Level.SEVERE, null, ex);
        }  
    }
}

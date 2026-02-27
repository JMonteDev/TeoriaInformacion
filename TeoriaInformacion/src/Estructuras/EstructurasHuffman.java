/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Estructuras;

import Estructuras.Arbol;
import Estructuras.Nodo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;



/**
 *
 * @author juanr
 */
public class EstructurasHuffman {
    private List<Frecuencia> frecuencias;
    private List caracteres;
    private List<Nodo> nodos;
    private static Map codigos = new HashMap();
    private static Arbol arbolHuffman = new Arbol();

    public EstructurasHuffman(){
        frecuencias = new ArrayList();
        caracteres = new ArrayList();
        nodos = new ArrayList();
    }
    
    public static Arbol getArbolHuffman() {
        return arbolHuffman;
    }

    public static void setArbolHuffman(Arbol aArbolHuffman) {
        arbolHuffman = aArbolHuffman;
    }
    
    public List<Frecuencia> getFrecuencias() {
        return frecuencias;
    }

    public List getCaracteres() {
        return caracteres;
    }
    
    public List<Nodo> getNodos() {
        return nodos;
    }
    
    public static Map getCodigos() {
        return codigos;
    }
    
    public boolean aumentar(char c){ // AUMENTA EN UNO LA FRECUENCIA DEL CARACTER C
        boolean resultado = false;
        Frecuencia f;
        Iterator iterator = this.frecuencias.iterator();
        while(iterator.hasNext()){
            f = (Frecuencia)iterator.next();
            if(f.getCaracter() == c){
                resultado = true;
                f.aumentarCantidad();
            }
        }
        return resultado;
    }
    
    public void calcularFrecuencias(byte[] bytes){ // AUMENTA LA CANTIDAD DEL CARACTER C O LO AGREGA EN CASO DE SER LA PRIMERA OCURRENCIA
        char c;
        for(int i = 0; i < bytes.length; i++){
            c = (char)bytes[i];
            if(caracteres.contains(c)){
                this.aumentar(c);
            }
            else{
                Frecuencia f = new Frecuencia(c);
                this.caracteres.add(c);
                this.frecuencias.add(f);
            }
        }
    }
    
    public Arbol armarNodos(){
        nodos.clear();
        Collections.sort(frecuencias);  //SE ORDENAN TODAS LAS FRECUENCIAS DE MENOR A MAYOR
        Iterator<Frecuencia> iteratorFrecuencia = this.frecuencias.iterator();
        while(iteratorFrecuencia.hasNext()){  // SE PONEN LAS FRECUENCIAS EN UNA LISTA DE NODOS
            Nodo nuevo = new Nodo();
            nuevo.setFrecuencia(iteratorFrecuencia.next());
            this.nodos.add(nuevo);
        }
        int indice = 0; // SIEMPRE SE MANTIENE EN CERO, ES EL PRINCIPIO DE LA LISTA
        do{  
            //DECLARACIONES
            Nodo nuevo = new Nodo();
            Nodo primero = new Nodo();
            Nodo segundo = new Nodo();
            Nodo temporal, derecho, izquierdo;
            Frecuencia nueva;
            Frecuencia auxiliar;
            
            //SETEA EL PRIMER NODO A EMPAREJAR
            temporal = this.nodos.get(indice);
            auxiliar = new Frecuencia(temporal.getFrecuencia().getCaracter(), temporal.getFrecuencia().getCantidad());
            
            primero.setPadre(nuevo);
            primero.setFrecuencia(auxiliar);
            nuevo.setHojaIzquierda(primero);
            
            //LE PONE AMBOS HIJOS, SI ES QUE LOS TIENE
            derecho = temporal.getHojaDerecha(); 
            if(derecho != null){
                primero.setHojaDerecha(derecho);
            }
            
            izquierdo = temporal.getHojaIzquierda();
            if(izquierdo != null){
                primero.setHojaIzquierda(izquierdo);
            }
            //LO REMUEVE DE LA LISTA
            this.nodos.remove(indice);
            
            
            if(nodos.size()>=1){
                // SETEA EL SEGUNDO NODO A EMPAREJAR
                temporal = this.nodos.get(indice);
                auxiliar = new Frecuencia(temporal.getFrecuencia().getCaracter(), temporal.getFrecuencia().getCantidad());
                
                segundo.setPadre(nuevo);
                segundo.setFrecuencia(auxiliar);
                nuevo.setHojaDerecha(segundo);
                
                //LE PONE AMBOS HIJOS, SI ES QUE LOS TIENE
                derecho = temporal.getHojaDerecha();
                if(derecho != null){
                    segundo.setHojaDerecha(derecho);
                }
                
                izquierdo = temporal.getHojaIzquierda();
                if(izquierdo != null){
                    segundo.setHojaIzquierda(izquierdo);
                }
                //LO REMUEVE DE LA LISTA
                this.nodos.remove(indice);
                
                //SUMA LAS FRECUENCIAS DE AMBOS NODOS (PRIMERO Y SEGUNDO)
                nueva = new Frecuencia(primero.getFrecuencia().getCantidad() + segundo.getFrecuencia().getCantidad());
            }
            else{
                nueva = new Frecuencia(primero.getFrecuencia().getCantidad());
            }
            //SE ARMA Y AGREGA EL NUEVO NODO
            nuevo.setFrecuencia(nueva);
            this.nodos.add(nuevo);
            
            //SE ORDENA LA LISTA CON EL NUEVO NODO
            Collections.sort(nodos);
            
        }while(nodos.size()>1);
        
        //SE SETEA LA RAIZ DEL ARBOL
        Arbol resultado = new Arbol(nodos.get(indice));
        return resultado;
    }
    
    public static void limpiarCodigos(){ // AGREGA EL CODIGO EN EL MAP DE CODIGOS DONDE LA KEY ES EL CARACTER
        codigos.clear();
    }
    
    public static void agregarCodigo(char c, List codigo){ // AGREGA EL CODIGO EN EL MAP DE CODIGOS DONDE LA KEY ES EL CARACTER
        int[] nuevoCodigo = new int[codigo.size()];
        for(int i = 0; i < codigo.size(); i++) nuevoCodigo[i] = (int)codigo.get(i);
        codigos.put(c, nuevoCodigo);
    }
    
    public static int[] pedirCodigo(char c){
        return (int[])codigos.get(c);
    }
    
    public static Set claves(){
        return codigos.keySet();
    }
    
    public static void imprimirCodigos(){
        Set claves = codigos.keySet();
        for(Object c : claves){
            System.out.println("CARACTER -> " + (char)c);
            int[] codigo = (int[])codigos.get(c);
            System.out.println("CODIGO -> " + Arrays.toString(codigo));
        }
    }
    
    public void imprimirFrecuencias(){
        frecuencias.forEach((f) -> {
            System.out.println((byte)f.getCaracter() + " " + f.getCantidad());
        });
    }
    
    public void imprimirCaracteres(){
        caracteres.forEach((c) -> {
            System.out.println((char)c);
        });
    }
    
    public void imprimirNodos(){
        nodos.forEach((n) -> {
            System.out.println(n.getFrecuencia().getCaracter() + " " + n.getFrecuencia().getCantidad());
        });
    }
    
    public byte[] frecuencia2Bytes (byte[] bytes){
        List<Byte> frecuenciaBytes = new ArrayList();
        for(Frecuencia n: frecuencias) 
        {
            frecuenciaBytes.add((byte)n.getCaracter());
            for(int i=0; i<Integer.toString(n.getCantidad()).length(); i++) frecuenciaBytes.add((byte)Integer.toString(n.getCantidad()).charAt(i));
            frecuenciaBytes.add((byte)'-');
        }
        frecuenciaBytes.add((byte)'-');
        frecuenciaBytes.add((byte)'-');
        
        int cantidad = frecuenciaBytes.size() + bytes.length;
        
        byte[] bytes2 = new byte[cantidad];
        int h=0;
        for (byte n: frecuenciaBytes)
        {
            bytes2[h] = n;
            h++;
        }
        
        for (int i=0; h < cantidad; h++, i++)
        {
            bytes2[h] = bytes[i];
        }
        
        return bytes2;
    }
    
    public byte[] bytes2Frecuencia (byte[] bytes){
        frecuencias.clear();
        int i=0;
        while (!((char)bytes[i] == '-' && (char)bytes[i+1] == '-' && (char)bytes[i+2] == '-'))
        {
            if (i>0) i++;
            char caracter = (char)bytes[i];
            int suma=0;
            i++;
            while ((char)bytes[i] != '-')
            {
                suma = (suma*10) + Character.getNumericValue((char)bytes[i]);
                i++;
            }
            Frecuencia f = new Frecuencia(caracter, suma);
            frecuencias.add(f);
        }
        
        i = i+3;
        int cantidad = bytes.length-i;
        byte[] bytes2 = new byte[cantidad];
        for (int j=0; j<cantidad; j++, i++)
        {
            bytes2[j] = bytes[i];
        }
        
        return bytes2;
    }
}

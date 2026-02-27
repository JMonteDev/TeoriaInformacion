/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Algoritmos;

import Estructuras.Arbol;
import Estructuras.EstructurasHuffman;
import Estructuras.Nodo;
import java.util.ArrayList;
import java.util.List;



public class Huffman {
   
    public static byte[] huffmanizar(byte[] bytes){
        char c;
        List resultado = new ArrayList();
        int byteActual = 0, cantByte = 7;
        for(int caracterActual = 0; caracterActual < bytes.length; caracterActual++){
            c = (char)bytes[caracterActual];
            int[] codigo;
            codigo = EstructurasHuffman.pedirCodigo(c);
            for(int i = 0;  i < codigo.length; i++, cantByte--){
                byteActual += codigo[i] * Math.pow(2, cantByte);
                
                if(cantByte == 0){
                    resultado.add((byte)byteActual);
                    byteActual = 0;
                    cantByte = 8;
                }
            }
        }
        if (cantByte != -1)
        {
            resultado.add((byte)byteActual);
            byteActual = 0;
            while(cantByte < 8)
            {
                byteActual++;
                cantByte++;
            }
            resultado.add((byte)byteActual);
        }
            
        byte[] resultadoFinal = new byte[resultado.size()];
        int i = 0;
        for(Object o: resultado){
            resultadoFinal[i] = (byte)o;
            i++;
        }
        return resultadoFinal;
    }
    
    public static byte[] deshuffmanizar(byte[] bytes, Arbol arbolHuffman){
        List resultado = new ArrayList();
        int byteActual;
        int j=0;
        int[] bits = new int[8];
        Nodo actual = arbolHuffman.getRaiz();
        
        for(int indice = 0; indice < (bytes.length-1); indice++){
            if (bytes[indice] < 0)
            {
                byteActual = 256 + bytes[indice];
            }
            else
            {
                byteActual = bytes[indice];
            }
            for (int i = 7; i >= 0; i--)
            {
                j++;
                bits[i] = byteActual % 2;
                byteActual = byteActual / 2;
            }
            int limite=7;
            if (indice == (bytes.length-2))
            {
                limite = (bytes[bytes.length-1]);
            }
            for(int posicion = 0; posicion <= limite; posicion++)
            {
                if(actual.esHoja()){
                    resultado.add(actual.getFrecuencia().getCaracter());
                    actual = arbolHuffman.getRaiz();
                }
                if(bits[posicion] == 0){
                    actual = actual.getHojaIzquierda();
                }
                else{
                    actual = actual.getHojaDerecha();
                }
            } 
        }
        bytes = new byte[resultado.size()];
        int indice = 0;
        for(Object o : resultado){
            bytes[indice] = (byte)((char)resultado.get(indice));
            indice++;
        }
        return bytes;
    }
}

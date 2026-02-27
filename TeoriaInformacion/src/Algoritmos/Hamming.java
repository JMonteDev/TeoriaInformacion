/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Algoritmos;

import Estructuras.Modulo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 *
 * @author juanr
 */
public class Hamming {
    
    private int tamañoModulo;
    private int cantControl;
    
    private boolean isControl(int posicion){
        boolean resultado = false;
        for(int i = 0; i < cantControl; i++){
            resultado = posicion == (Math.pow(2, i)-1);
            if(resultado) i = cantControl;
        }
        return resultado;
    }
    
    
    
    private int[][] obtenerMatriz(){
        int[][] matrizHamming = new int[tamañoModulo][cantControl]; // 256 filas por 9 columnas
        
        int bitModulo;
	int indice = 0, avance = 1, posAvance;
        boolean siONo, inicio = true;
	
	
	for (int columna = 0; columna < cantControl; columna++) //Con esto obtenemos la matriz para hamminizar
 	{
            siONo = false;
            for (bitModulo = 0; bitModulo < tamañoModulo;)
            {	
                if(inicio == true)
                {
                    posAvance = 1;
                    inicio = false;
                } 
                else
                {
                    posAvance = 0;
                }
                for(; posAvance < avance && bitModulo < tamañoModulo; posAvance++, bitModulo++)
                {
                    if(siONo == true)
                    {
                        matrizHamming[indice][columna] = 1;
                        indice++;
                    }
                    else
                    {
                        matrizHamming[indice][columna] = 0;
                        indice++;
                    }
                }
                siONo = siONo == false;
            }
            avance += Math.pow(2, columna);
            inicio = true;
            indice = 0;
	}
        
        return matrizHamming;
    }
    
    
    
    private List obtenerModulos(byte[] bytes){
        List<Modulo> modulos = new ArrayList();
        int byteActual = 0;
        int posByteActual = 0;
        int bitModulo;
        int[] bits = new int[8];
        
        for(int posArregloByte = 0; posArregloByte < bytes.length;){
            Modulo modulo = new Modulo(tamañoModulo);
            for(bitModulo = 0; bitModulo < tamañoModulo;){
                if(posArregloByte < bytes.length){
                    if(posByteActual == 0){
                        if (bytes[posArregloByte] < 0)
                        {
                            byteActual = 256 + bytes[posArregloByte];
                        }
                        else
                        {
                            byteActual = bytes[posArregloByte];
                        }
                        for (int i = 7; i >= 0; i--)
                        {
                            bits[i] = byteActual % 2;
                            byteActual = byteActual / 2;
                        }
                    }
                }
                else{
                    if(posByteActual == 0)
                    {break;}
                }
                for(;posByteActual < 8 && bitModulo < tamañoModulo;){
                    if(isControl(bitModulo)){
                        modulo.agregarBit(2);
                    }
                    else{
                        modulo.agregarBit(bits[posByteActual]);
                        posByteActual++;
                    }
                    bitModulo++;
                }
                if(posByteActual == 8){
                    posByteActual = 0;
                    posArregloByte++;
                }
            }
            
            if (bitModulo < tamañoModulo)
            {
                modulo.agregarBit(3);
            }
            modulos.add(modulo);
        }
        return modulos;
    }
    
    
    
    private void imprimirModulos(List<Modulo> modulos){
        for(Modulo o : modulos){
            int[] bits = o.getModulo();
            for(int i = 0; i < bits.length; i++){
                System.out.print(bits[i] + " - ");
            }
            System.out.println("");
        }
    }
    
    private void multiplicarMatriz(List<Modulo> modulos, int[][] matriz){
        for(Modulo m: modulos){
            for (int columna = 0; columna < cantControl; columna++) //Con esto obtenemos la matriz para hamminizar
            {
                int suma=0;
                for (int bitModulo = 0; bitModulo < tamañoModulo; bitModulo++)
                {
                    if(m.tomarPos(bitModulo) != 3) suma += m.tomarPos(bitModulo) * matriz[bitModulo][columna];//nuevo
                }
                m.modificarPos((int)Math.pow(2, columna)-1, suma % 2);
            }
        }
    }   
    
    private byte[] armarBytes(List<Modulo> modulos){
        int byteActual = 0;
        int posByteActual = 7;
        List<Byte> bytes = new ArrayList();
        
        for(Modulo m: modulos){
            for(int i = 0; i < tamañoModulo; i++){
                if (m.tomarPos(i) == 3){break;}
                
                byteActual += (int)Math.pow(2, posByteActual) * m.tomarPos(i);
                posByteActual--;
                
                if(posByteActual == -1)
                {
                    bytes.add((byte)byteActual);
                    posByteActual = 7; 
                    byteActual = 0;
                }
            }
        }
        if(posByteActual >= 0){
            bytes.add((byte)byteActual);
        }
        
        int cantBytes = bytes.size();
        byte[] nuevosBytes = new byte[cantBytes+1];
        
        if(tamañoModulo == 256){
            nuevosBytes[0] = Byte.parseByte("00000001", 2);
        }
        if(tamañoModulo == 1024){
            nuevosBytes[0] = Byte.parseByte("00000010", 2);
        }
        if(tamañoModulo == 2048){
            nuevosBytes[0] = Byte.parseByte("00000100", 2);
        }
        if(tamañoModulo == 4096){
            nuevosBytes[0] = Byte.parseByte("00001000", 2);
        }
        
        for(int i = 1; i <= cantBytes; i++){
            nuevosBytes[i] = (byte)bytes.get(i-1);
        }
        
        return nuevosBytes;
    }
    
    
    private List obtenerModulosProtegidos(byte[] bytes){
        List<Modulo> modulos = new ArrayList();
        int byteActual = 0;
        int posByteActual = 0;
        int bitModulo;
        int[] bits = new int[8];
        for(int posArregloByte = 0; posArregloByte < bytes.length;){
            Modulo modulo = new Modulo(tamañoModulo);
            for(bitModulo = 0; bitModulo < tamañoModulo;){
                if(posByteActual == 0){
                    if(posArregloByte < bytes.length){ // controla si estas adentro del archivo
                        if (bytes[posArregloByte] < 0)
                        {
                            byteActual = 256 + bytes[posArregloByte];
                        }
                        else
                        {
                            byteActual = bytes[posArregloByte];
                        }
                        for (int i = 7; i >= 0; i--)
                        {
                            bits[i] = byteActual % 2;
                            byteActual = byteActual / 2;
                        }
                    }
                    else{
                        if(posByteActual == 0) {break;}
                    }
                }
                for(;posByteActual < 8 && bitModulo < tamañoModulo;)
                {
                    modulo.agregarBit(bits[posByteActual]);
                    posByteActual++;
                    bitModulo++;
                }
                if(posByteActual == 8){
                    posByteActual = 0;
                    posArregloByte++;
                }
            }
            
            if (bitModulo < tamañoModulo)
            {
                modulo.agregarBit(3);
            }
            modulos.add(modulo);
        }
        return modulos;
    }
    
    private byte[] desprotegerBytes(List<Modulo> modulos){
        int byteActual = 0;
        int posByteActual = 7;
        List<Byte> bytes = new ArrayList();
        
        for(Modulo m: modulos){
            for(int i = 0; i < tamañoModulo; i++){
                if (m.tomarPos(i) == 3){break;}
                if(!this.isControl(i)){
                    byteActual += (int)Math.pow(2, posByteActual) * m.tomarPos(i);
                    posByteActual--;
                }
                if(posByteActual == -1){
                    bytes.add((byte)byteActual);
                    posByteActual = 7; 
                    byteActual = 0;
                }
            }
        }
        byte[] bytesDesprotegidos = new byte[bytes.size()];
        for(int i = 0; i < bytes.size(); i++){
            bytesDesprotegidos[i] = (byte)bytes.get(i);
        }
        return bytesDesprotegidos;
    }
    
    private void colocarErrores(List<Modulo> modulos){
        Iterator iterador = modulos.iterator();
        Modulo m;
        int tamano = tamañoModulo;
        while(iterador.hasNext()){
            m = (Modulo)iterador.next();
            if (!iterador.hasNext())
            {
                int i;
                for(i=0; i < tamañoModulo; i++){
                    if (m.tomarPos(i) == 3) {break;}
                }
                tamano = i-1;
            }
            int random = (int)(Math.random() * tamano);
            if (m.tomarPos(random) == 1) m.modificarPos(random, 0);
            else m.modificarPos(random, 1);
        }
        return;
    }
    
    private List<int[]> calcularErrores(List<Modulo> modulos, int[][] matriz){
        List<int[]> comprobacion = new ArrayList();
        Iterator iterador = modulos.iterator();
        
        Modulo actual;
        while(iterador.hasNext()){
            actual = (Modulo)iterador.next();
            int[] comprobacionAux = new int[cantControl];
            for(int i = 0; i < cantControl; i++){
                int resultado = 0;
                for(int j = 0; j < tamañoModulo; j++){
                    if (actual.tomarPos(j) == 3) {break;} 
                    resultado = (resultado + (actual.tomarPos(j)*matriz[j][i]))%2;
                }
                comprobacionAux[i] = resultado;
            }
            comprobacion.add(comprobacionAux);
        }
        return comprobacion;
    }
    
    private void corregirErrores(List<Modulo> modulos, List<int[]> comprobacion){
        Modulo actual;
        Iterator iteradorModulos = modulos.iterator();
        Iterator iteradorComprobacion = comprobacion.iterator();
        
        while(iteradorModulos.hasNext()){
            actual = (Modulo)iteradorModulos.next();  
            int[] comprobacionAux = (int[])iteradorComprobacion.next();
            int decimal = 0;
            for (int i=0; i < cantControl; i++)
            {
                decimal += Math.pow(2, i)*comprobacionAux[i];
            }
            if (decimal > 0) 
            {
                if (actual.tomarPos(decimal-1) == 1) actual.modificarPos(decimal-1, 0);
                else actual.modificarPos(decimal-1, 1);
            }
        }   
        
        return;
    }
    
    public byte[] hamminizar(byte[] bytes, int tamañoModuloAux){
        
        //Calculamos la cantidad de controles que el modulo tendra
        int cantControlAux = ((int)(Math.log(tamañoModuloAux)/Math.log(2)))+1;
        this.tamañoModulo = tamañoModuloAux;
        this.cantControl = cantControlAux;
        
        //Obtenemos la matriz para hamminizar segun el tamaño de modulo
        int[][] matrizHamming = this.obtenerMatriz();
        
        //Comenzamos a modularizar los bytes
        List<Modulo> modulos = this.obtenerModulos(bytes);
        
        byte[] bytesNuevos;
        
        this.multiplicarMatriz(modulos, matrizHamming);
        
        this.colocarErrores(modulos);
        
        return this.armarBytes(modulos);
    }
    
    
    
    public byte[] deshamminizarSinProteccion(byte[] bytes){
        int tamModulo = (int)bytes[0];
        
        if(tamModulo == 1){
            tamañoModulo = 256;
        }
        if(tamModulo == 2){
            tamañoModulo = 1024;
        }
        if(tamModulo == 4){
            tamañoModulo = 2048;
        }
        if(tamModulo == 8){
            tamañoModulo = 4096;
        }
        cantControl = ((int)(Math.log(tamañoModulo)/Math.log(2)))+1;
        
        byte[] bytesPreparados = new byte[bytes.length-1];
                
        for(int i = 0; i < bytes.length-1; i++){
            bytesPreparados[i] = bytes[i+1];
        }
        
        List<Modulo> modulos = this.obtenerModulosProtegidos(bytesPreparados);
        
        return this.desprotegerBytes(modulos);
    }
    
    
    
    public byte[] deshamminizarConProteccion(byte[] bytes){
        int tamModulo = (int)bytes[0];
        
        if(tamModulo == 1){
            tamañoModulo = 256;
        }
        if(tamModulo == 2){
            tamañoModulo = 1024;
        }
        if(tamModulo == 4){
            tamañoModulo = 2048;
        }
        if(tamModulo == 8){
            tamañoModulo = 4096;
        }
        cantControl = ((int)(Math.log(tamañoModulo)/Math.log(2)))+1;
        
        byte[] bytesPreparados = new byte[bytes.length-1];
                
        for(int i = 0; i < bytes.length-1; i++){
            bytesPreparados[i] = bytes[i+1];
        }
        
        List<Modulo> modulos = this.obtenerModulosProtegidos(bytesPreparados);
        
        int[][] matrizHamming = this.obtenerMatriz();
        List<int[]> comprobacion = this.calcularErrores(modulos, matrizHamming);
        
        this.corregirErrores(modulos, comprobacion);  
        
        return this.desprotegerBytes(modulos);
    }
}

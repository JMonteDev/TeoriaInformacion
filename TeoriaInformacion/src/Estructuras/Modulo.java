/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Estructuras;

/**
 *
 * @author juanr
 */
public class Modulo {
    private int[] modulo;
    private int indice;
    private final int tamaño;
    
    public Modulo(int tamaño){
        modulo = new int[tamaño];
        indice = 0;
        this.tamaño = tamaño;
    }
    
    public int[] getModulo(){
        return this.modulo;
    }
    
    public void setModulo(int[] modulo){
        this.modulo = modulo;
    }
    
    public void agregarBit(int bit){
        modulo[indice] = bit;
        indice++;
    }
    
    public void modificarPos(int pos ,int bit){
        modulo[pos] = bit;
    }
    
    public int tomarPos(int pos){
        return modulo[pos];
    }
    
    public int getTamaño(){
        return this.tamaño;
    }
}

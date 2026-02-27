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
public class Frecuencia implements Comparable{
    private char caracter;
    private int cantidad;
    
    public Frecuencia(char c){
        this.caracter = c;
        this.cantidad = 1;
    }
    
    public Frecuencia(int c){
        this.cantidad = c;
    }
    
    public Frecuencia(char c, int n){
        this.caracter = c;
        this.cantidad = n;
    }
    
    public char getCaracter() {
        return caracter;
    }

    public void setCaracter(char caracter) {
        this.caracter = caracter;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
    
    public void aumentarCantidad(){
        this.cantidad++;
    }

    @Override
    public int compareTo(Object t) {
        int resultado = 0;
        if(this.cantidad < ((Frecuencia)t).cantidad)
            resultado = -1;
        else{
            if(this.cantidad > ((Frecuencia)t).cantidad)
                resultado = 1;
        }
        return resultado;
    }
}

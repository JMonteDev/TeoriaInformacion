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
public class Nodo implements Comparable {
 
    /* Declaraciones de variables */
    private Frecuencia f;
 
    private Nodo padre;
    private Nodo hojaIzquierda;
    private Nodo hojaDerecha;
    
    public Nodo(){
        this.padre = null;
        this.hojaIzquierda = null;
        this.hojaDerecha = null;
    }

    public Nodo getPadre() {
        return padre;
    }
 
    public void setPadre(Nodo padre) {
        this.padre = padre;
    }
 
    public Nodo getHojaIzquierda() {
        return hojaIzquierda;
    }
 
    public void setHojaIzquierda(Nodo hojaIzquierda) {
        this.hojaIzquierda = hojaIzquierda;
    }
 
    public Nodo getHojaDerecha() {
        return hojaDerecha;
    }
 
    public void setHojaDerecha(Nodo hojaDerecha) {
        this.hojaDerecha = hojaDerecha;
    }

    public Frecuencia getFrecuencia() {
        return f;
    }

    public void setFrecuencia(Frecuencia f) {
        this.f = f;
    }

    @Override
    public int compareTo(Object t) {
        int resultado = 0;
        if(this.f.getCantidad() < ((Nodo)t).f.getCantidad())
            resultado = -1;
        else{
            if(this.f.getCantidad() > ((Nodo)t).f.getCantidad())
                resultado = 1;
        }
        return resultado;
    }
    
    public boolean esHoja(){
        return (this.hojaDerecha == null && this.hojaIzquierda == null); //PROBAR
    }
}

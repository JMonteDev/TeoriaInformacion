/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Estructuras;


import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author juanr
 */
public class Arbol {
 
    private Nodo raiz;
    private int indice = -1;

    public Arbol( Nodo raiz ) {
        this.raiz = raiz;
    }

    Arbol() {
        this.raiz = null;
    }
 
    public Nodo getRaiz() {
        return raiz;
    }
 
    public void setRaiz(Nodo raiz) {
        this.raiz = raiz;
    }
    
    

    public void armarCodigos() {
        EstructurasHuffman.limpiarCodigos();
        this.armarCodigo(this.raiz);
    }
    
    private void armarCodigo(Nodo n){
        List numeros = new ArrayList();
        this.armarCodigo(n, numeros);
    }
    
    private void armarCodigo(Nodo n, List numeros){
        if(n != null){    
            if(n.esHoja()){
                EstructurasHuffman.agregarCodigo(n.getFrecuencia().getCaracter(), numeros); // ACA SE AGREGA EL CODIGO
            }
            else{
                //SI TIENE HIJOS, ENTONCES SI O SI TIENE AL IZQUIERDO, POR COMO SE ARMA EL ARBOL, POR ESO NO HACE FALTA PREGUNTAR 
                //Y SE ARRANCA DIRECTAMENTE POR EL IZQUIERDO
                numeros.add(0);
                indice++;
                armarCodigo(n.getHojaIzquierda(), numeros);

                numeros.add(1);
                indice++;
                armarCodigo(n.getHojaDerecha(), numeros);
            }
            if(numeros.size()>0){ //USADO PARA BORRAR NUMEROS DEL CODIGO CUANDO SE RETROCEDE EN EL ARBOL POR HABER LLEGADO A UN NODO HOJA
                numeros.remove(indice);
                indice--;
            }
        }
    }
    
    public void imprimirArbol(){
        System.out.println(" ---ARBOL---");
        this.imprimirArbol(this.raiz);
        System.out.println(" ---FIN ARBOL---");
    }
    
    private void imprimirArbol(Nodo n){
        if(n != null){
            this.imprimirArbol(n.getHojaIzquierda());
            if(n.esHoja()) System.out.println("CARACTER -> " + n.getFrecuencia().getCaracter() + "     CANTIDAD -> " + n.getFrecuencia().getCantidad());
            this.imprimirArbol(n.getHojaDerecha());
        }
    }
    
    /*public void arbol2Bytes(List<Byte> arbolBytes){
        System.out.println(" ---ARBOL---");
        String path="";
        this.arbol2Bytes(this.raiz, arbolBytes, path);
        System.out.println(" ---FIN ARBOL---");
    }
    
    private void arbol2Bytes(Nodo n, List<Byte> arbolBytes, String path){
        if(n != null){
            this.arbol2Bytes(n.getHojaIzquierda(), arbolBytes, path+"I");
            if(n.esHoja()) 
            {
                for(int i=0; i<path.length(); i++) arbolBytes.add((byte)path.charAt(i));
                arbolBytes.add((byte)n.getFrecuencia().getCaracter());
                for(int i=0; i<Integer.toString(n.getFrecuencia().getCantidad()).length(); i++) arbolBytes.add((byte)Integer.toString(n.getFrecuencia().getCantidad()).charAt(i));
                arbolBytes.add((byte)'-');
            }
            this.arbol2Bytes(n.getHojaDerecha(), arbolBytes, path+"D");
        }
    }*/
}
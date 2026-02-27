/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Utilidades;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author josep
 */
public class Estadistica {
        /*public byte[] actualizarPromUltVez (byte[] bytes, int tiempo, int megas, String choice, boolean promedio, int secondFile){ // promedio en TRUE si tambien se debiese calcular
            List<Byte> auxBytes = new ArrayList();
            int barras=0, indice=0, cantidadBarras=0, cantidadBarrasAux=0;
            int inicio, rebalse=0;
            boolean igual=false, menos=false, huf=false;
            switch(choice){
                case "HUF":
                    huf=true;
                    if (promedio) cantidadBarrasAux=6;
                    cantidadBarras=1;
                    break;
                case "HAM256":
                    if (promedio) cantidadBarrasAux=7;
                    cantidadBarras=2;
                    break;
                case "HAM1024":
                    if (promedio) cantidadBarrasAux=8;
                    cantidadBarras=3;
                    break;
                case "HAM2048":
                    if (promedio) cantidadBarrasAux=9;
                    cantidadBarras=4;
                    break;
                case "HAM4096":
                    if (promedio) cantidadBarrasAux=10;
                    cantidadBarras=5;
                    break;
            }
            
            while(barras < cantidadBarras) //ENCONTRAR DONDE HAY QUE ACTUALIZAR LA ULT VEZ
            {
                auxBytes.add(bytes[indice]);
                if ((char)bytes[indice] == '/') barras++;
                indice++;
            }
            inicio = indice;
            
            while(!igual) 
            {
                if ((char)bytes[indice] == '=') {auxBytes.add(bytes[indice]); igual=true;}
                else rebalse--;
                indice++;
            }
            
            while(!menos)
            {
                if ((char)bytes[indice] == '-') {auxBytes.add(bytes[indice]); menos=true;}
                else rebalse--;
                indice++; 
            }
            
            rebalse += this.actualizarMbxS(auxBytes, megas, tiempo, inicio);
            
            int[] indice2 = new int[2];
            if(promedio) indice2 = this.actualizarValor(auxBytes, bytes, barras, cantidadBarrasAux, indice, rebalse, tiempo, megas, 0, secondFile);
            /*if (promedio && huf)
            {
                indice2 = this.actualizarValor(auxBytes, bytes, cantidadBarrasAux, 11, indice2[0], indice2[1], tiempo, megas, 1, secondFile);
                indice2 = this.actualizarValor(auxBytes, bytes, 11, 12, indice2[0], indice2[1], tiempo, megas, 2, secondFile);
                indice2 = this.actualizarValor(auxBytes, bytes, 12, 13, indice2[0], indice2[1], tiempo, megas, 3, secondFile);
            }*//*
            if(promedio) indice = indice2[0];
            
            while (indice != bytes.length)
            {
                auxBytes.add(bytes[indice]);
                indice++;
            }
            
            
            
            byte[] bytes2 = new byte[auxBytes.size()];
            int i=0;
            for (byte n: auxBytes)
            {
                bytes2[i] = n;
                i++;
            }
            return bytes2;
        }
    
        private int[] actualizarValor (List<Byte> auxBytes, byte[] bytes, int barras, int cantidadBarrasAux, int indice, int rebalse, int tiempo, int megas, int huf, int secondFile)
        {
            int cantidadAux1=0, cantidadAux2=0;
            int inicioAux=0, rebalseAux=0;
            boolean igualAux=false, menosAux=false;
            
            while(indice < rebalse)
            {
                auxBytes.add(bytes[indice]);
                indice++;
            }

            while(barras < cantidadBarrasAux)
            {
                auxBytes.add(bytes[indice]);
                if ((char)bytes[indice] == '/') barras++;
                indice++;
            }
            inicioAux = indice + rebalse;

            while(!igualAux)
            {
                if ((char)bytes[indice] != '=') {cantidadAux1 = (cantidadAux1*10) + Character.getNumericValue((char)bytes[indice]); rebalseAux--;}
                else {auxBytes.add(bytes[indice]); igualAux=true;}
                indice++;
            }

            while(!menosAux)
            {
                if ((char)bytes[indice] != '-') {cantidadAux2 = (cantidadAux2*10) + Character.getNumericValue((char)bytes[indice]); rebalseAux--;}
                else {auxBytes.add(bytes[indice]); menosAux=true;}
                indice++;
            }
            
            switch(huf)
            {
                case 0:
                    tiempo = (int)(100/(float)megas)*tiempo;
                    rebalseAux += this.actualizarPromedio(auxBytes, cantidadAux1, cantidadAux2, inicioAux, tiempo);
                    break;    
                case 1:
                    rebalseAux += this.actualizarPorcentaje(auxBytes, cantidadAux1, cantidadAux2, inicioAux, megas, secondFile);
                    break;  
                case 2:
                    System.out.println("megas " + megas + " tiempo " + tiempo + " cant1 " + cantidadAux1 + " cant2 " + cantidadAux2);
                    if (((float)megas/(float)tiempo) > ((float)cantidadAux1/(float)cantidadAux2)) {rebalseAux += this.actualizarMbxS(auxBytes, megas, tiempo, inicioAux); /*System.out.println("mejor caso con megas");*//*} //mejor caso
                    else {rebalseAux += this.actualizarMbxS(auxBytes, cantidadAux1, cantidadAux2, inicioAux); /*System.out.println("mejor caso con cants");*//*}
                    break;  
                case 3:
                    System.out.println("megas " + megas + " tiempo " + tiempo + " cant1 " + cantidadAux1 + " cant2 " + cantidadAux2);
                    if (((float)megas/(float)tiempo) < ((float)cantidadAux1/(float)cantidadAux2)) {rebalseAux += this.actualizarMbxS(auxBytes, megas, tiempo, inicioAux); /*System.out.println("peor caso con megas");*//*} //peor caso
                    else {rebalseAux += this.actualizarMbxS(auxBytes, cantidadAux1, cantidadAux2, inicioAux); /*System.out.println("peor caso con cants");*//* }
                    break;  
            }
            
            int[] indice2 = {indice, rebalseAux};
            return indice2;
        }
        */
    
        public byte[] actualizarPromUltVez (byte[] bytes, int tiempo, int megas, int choice, int secondFile){ 
            List<Byte> auxBytes = new ArrayList();
            int barras=0, indice=0;
            int inicio, rebalse=0;
            int cantidadAux1=0, cantidadAux2=0;
            boolean igual=false, menos=false, huf=false;
            
            while(barras < choice) //ENCONTRAR DONDE HAY QUE ACTUALIZAR LA ULT VEZ
            {
                auxBytes.add(bytes[indice]);
                if ((char)bytes[indice] == '/') barras++;
                indice++;
            }
            inicio = indice;
            
            while(!igual) 
            {
                if ((char)bytes[indice] == '=') {auxBytes.add(bytes[indice]); igual=true;}
                else {cantidadAux1 = (cantidadAux1*10) + Character.getNumericValue((char)bytes[indice]); rebalse--;}
                indice++;
            }
            
            while(!menos)
            {
                if ((char)bytes[indice] == '-') {auxBytes.add(bytes[indice]); menos=true;}
                else {cantidadAux2 = (cantidadAux2*10) + Character.getNumericValue((char)bytes[indice]); rebalse--;}
                indice++; 
            }
            
            switch(choice)
            {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                    rebalse += this.actualizarMbxS(auxBytes, megas, tiempo, inicio);
                    break;
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                    rebalse += this.actualizarPromedio(auxBytes, cantidadAux1, cantidadAux2, inicio, tiempo);
                    break;
                case 11:
                    rebalse += this.actualizarPorcentaje(auxBytes, cantidadAux1, cantidadAux2, inicio, megas, secondFile);
                    break;
                case 12:
                    if (((float)megas/(float)tiempo) > ((float)cantidadAux1/(float)cantidadAux2)) rebalse += this.actualizarMbxS(auxBytes, megas, tiempo, inicio); //mejor caso
                    else rebalse += this.actualizarMbxS(auxBytes, cantidadAux1, cantidadAux2, inicio);
                    break;
                case 13:
                    if (((float)megas/(float)tiempo) < ((float)cantidadAux1/(float)cantidadAux2)) rebalse += this.actualizarMbxS(auxBytes, megas, tiempo, inicio); //peor caso
                    else rebalse += this.actualizarMbxS(auxBytes, cantidadAux1, cantidadAux2, inicio);
                    break;                    
            }
            
            while (indice != bytes.length)
            {
                auxBytes.add(bytes[indice]);
                indice++;
            }
            
            byte[] bytes2 = new byte[auxBytes.size()];
            int i=0;
            for (byte n: auxBytes)
            {
                bytes2[i] = n;
                i++;
            }
            return bytes2;
        }        
        
        private int actualizarMbxS(List<Byte> auxBytes, int megas, int tiempo, int inicio)
        {
            for(int i=(Integer.toString(megas).length()-1); i>=0; i--) auxBytes.add(inicio, (byte)Integer.toString(megas).charAt(i));
            while (auxBytes.get(inicio) != 61) {/*System.out.println("inicio: " + inicio + " valor " + auxBytes.get(inicio));*/ inicio++;}
            inicio++;
            for(int i=(Integer.toString(tiempo).length()-1); i>=0; i--) auxBytes.add(inicio, (byte)Integer.toString(tiempo).charAt(i));
            return (Integer.toString(megas).length()+Integer.toString(tiempo).length());
        }
        
        private int actualizarPromedio(List<Byte> auxBytes, int promedio, int cantidad, int inicio, int tiempo)
        {
            cantidad++;
            promedio = ((promedio*(cantidad-1)) + tiempo) / (cantidad);
            for(int i=(Integer.toString(promedio).length()-1); i>=0; i--) auxBytes.add(inicio, (byte)Integer.toString(promedio).charAt(i));
            while (auxBytes.get(inicio) != 61) inicio++;
            inicio++;
            for(int i=(Integer.toString(cantidad).length()-1); i>=0; i--) auxBytes.add(inicio, (byte)Integer.toString(cantidad).charAt(i));
            return (Integer.toString(promedio).length()+Integer.toString(cantidad).length());
        }
        
        private int actualizarPorcentaje(List<Byte> auxBytes, int porcentaje, int cantidad, int inicio, int firstFile, int secondFile)
        {
            cantidad++;
            firstFile = (int)(100 - (((float)secondFile / (float)firstFile) * 100));
            porcentaje = ((porcentaje*(cantidad-1)) + firstFile) / (cantidad);
            for(int i=(Integer.toString(porcentaje).length()-1); i>=0; i--) auxBytes.add(inicio, (byte)Integer.toString(porcentaje).charAt(i));
            while (auxBytes.get(inicio) != 61) inicio++;
            inicio++;
            for(int i=(Integer.toString(cantidad).length()-1); i>=0; i--) auxBytes.add(inicio, (byte)Integer.toString(cantidad).charAt(i));
            return (Integer.toString(porcentaje).length()+Integer.toString(cantidad).length());
        }
        
        
        public List<Integer> getEstadisticas(byte[] bytes) {
            List<Integer> resultados = new ArrayList();
            int indice=0;
            
            while(indice < bytes.length)
            {
                int valor=0;
                boolean entro=false;
                while(bytes[indice] != 47 && bytes[indice] != 61 && bytes[indice] != 45 && bytes[indice] != 13)
                {
                    entro=true;
                    valor = (valor*10) + Character.getNumericValue((char)bytes[indice]);
                    indice++;
                }
                if (entro) resultados.add(valor);
                indice++;
            }
            
            return resultados;
        }
}

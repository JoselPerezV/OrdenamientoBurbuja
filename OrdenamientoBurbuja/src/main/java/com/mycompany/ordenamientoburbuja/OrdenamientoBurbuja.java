package com.mycompany.ordenamientoburbuja;

import java.util.Arrays;

public class OrdenamientoBurbuja {
    public static void main(String[] args) {
        int [] arr ={45, 22, 11, -4, 7, 3};
        System.out.println("Antes: "+Arrays.toString(arr));
                ordenar(arr);//lamamos al metodo
        System.out.println("Despues: "+Arrays.toString(arr));
          
}
   public static void ordenar(int[] arr){
             int n = arr.length;
             
             for(int i =0; i< n-1;i++){
             for(int j = i+1;j<n;j++){
            if(arr[i] > arr[j]){
                int aux = arr[j];
                arr[j]=arr[i];
                arr[i]=aux;
            
            }
        }
        }
       
        }
        
    }
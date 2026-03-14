/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Edgar
 */
public class Principal {
     public static void main(String args[]){
        int arr[] = {87,4,32,15,8,12,10,30,22};
        System.out.println("El arreglo original es: ");
        Utilerias.printArray(arr);
        System.out.println();
        
        int n = arr.length;
        Quicksort.QuickSort(arr, 0, n-1);
        
        System.out.println("El arreglo ordenado con QuickSort es: ");
        Utilerias.printArray(arr);
    }
}

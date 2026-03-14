public class Principal {

    public static void main(String args[]) 
    { 
        MergeSort mergeSort = new MergeSort();
        int arr[] = {87,4,32,15,8,90,12,10,30,22,90};
        System.out.println("El arreglo a ordenar es:");
        mergeSort.printArray(arr);
        System.out.println();
        
        int n=arr.length;
        mergeSort.sort(arr, 0, n-1);
        
        System.out.println("El arreglo ordenado es:");
        mergeSort.printArray(arr);
    } 
} 
    
    


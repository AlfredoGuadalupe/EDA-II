#include "ordenamientos.h"
#include "utilidades.h"
#include <stdio.h>
#include <stdlib.h>

/* 	Autor: Alcántara Guerrero Alfredo Guadalupe
	Desarollado en Dev-C++, versión 5.11.*/

void crearArray(int arr[],int size);

int main(){
	//para cambiar el tamaño del arreglo e debe cambiar el valor al que se le asigna x por el deseado
	//por ejemplo para un arreglo de 20 elementos debe quedar x=20.
	int op,x=40,a[x],c;
	do{
		printf("*****Selecciona el algoritmo con el cual quieres ordenar tus datos:\n\t1) InsertionSort\n\t2) SelectionSort\n\t3) QuickSort\n\t4) BubbleSort\n\t5) HeapSort\n\t6) Salir\n");
		scanf("%d",&op);
		switch(op){
			case 1:
				c=0;
				printf("Haz seleccionado InsertionSort\n\n");
				crearArray(a,x);
				c = insertionSort(a,x);
				printf("\n");
				printf("El arreglo ordenado es:\n");
				printArray(a,x);
				printf("\nEl numero de operaciones fue: %d \n\n",c);
				system("pause");
				printf("\n");
				break;
			case 2:
				c=0;
				printf("Haz seleccionado SelectionSort\n\n");
				crearArray(a,x);
				c = selectionSort(a,x);
				printf("\n");
				printf("El arreglo ordenado es:\n");
				printArray(a,x);
				printf("\nEl numero de operaciones fue: %d \n\n",c);
				system("pause");
				printf("\n");
				break;
			case 3:
				c=0;
				printf("Haz seleccionado QuickSort\n\n");
				crearArray(a,x);
				quickSort(a,0,x-1,&c);
				printf("\n");
				printf("El arreglo ordenado es:\n");
				printArray(a,x);
				printf("\nEl numero de operaciones fue: %d \n\n",c);
				system("pause");
				printf("\n");
				break;
			case 4:
				c=0;
				printf("Haz seleccionado BubbleSort\n\n");
				crearArray(a,x);
				c = bubbleSort(a,x);
				printf("\n");
				printf("El arreglo ordenado es:\n");
				printArray(a,x);
				printf("\nEl numero de operaciones fue: %d \n\n",c);
				system("pause");
				printf("\n");
				break;
			case 5:
				c = 0;
				printf("Haz seleccionado HeapSort\n\n");
				crearArray(a,x);
				HeapSort(a,x,&c);
				printf("El arreglo ordenado es:\n");
				printArray(a,x);
				printf("\nEl numero de operaciones fue: %d \n\n",c);
				system("pause");
				printf("\n");
				break;
			case 6:
				printf("\nHasta pronto\n\n");
				system("pause");
				printf("\n");
				break;
			default:
			printf("Opcion invalida. Selecciona otra opcion\n\n");
			system("pause");
		}
	}while(op != 6);
	return 0;
}

void crearArray(int arr[], int size){
	int i;
	srand(time(NULL));
  	for (i=0; i < size; i++){
  		arr[i] = rand();
	}
	printf("El arreglo a ordenar es:\n");
	printArray(arr,size);
	printf("\n");
}

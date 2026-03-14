#include "ordenamientos.h"
#include "utilidades.h"
#include <stdio.h>
#include <stdlib.h>

/* 	Autor: Alcántara Guerrero Alfredo Guadalupe
	Desarollado en Dev-C++, versión 5.11.*/

void crearArray(int arr[],int size);

int main(){
	int op,a[20];
	do{
		printf("*****Selecciona el algoritmo con el cual quieres ordenar tus datos:\n\t1) InsertionSort\n\t2) SelectionSort\n\t3) QuickSort\n\t4) BubbleSort\n\t5) HeapSort\n\t6) Salir\n");
		scanf("%d",&op);
		switch(op){
			case 1:
				printf("Haz seleccionado InsertionSort\n\n");
				crearArray(a,20);
				insertionSort(a,20);
				printf("\n");
				printf("El arreglo ordenado es:\n");
				printArray(a,20);
				system("pause");
				printf("\n");
				break;
			case 2:
				printf("Haz seleccionado SelectionSort\n\n");
				crearArray(a,20);
				selectionSort(a,20);
				printf("\n");
				printf("El arreglo ordenado es:\n");
				printArray(a,20);
				system("pause");
				printf("\n");
				break;
			case 3:
				printf("Haz seleccionado QuickSort\n\n");
				crearArray(a,20);
				quickSort(a,0,19);
				printf("\n");
				printf("El arreglo ordenado es:\n");
				printArray(a,20);
				system("pause");
				printf("\n");
				break;
			case 4:
				printf("Haz seleccionado BubbleSort\n\n");
				crearArray(a,20);;
				bubbleSort(a,20);
				printf("\n");
				printf("El arreglo ordenado es:\n");
				printArray(a,20);
				system("pause");
				printf("\n");
				break;
			case 5:
				printf("Haz seleccionado HeapSort\n\n");
				crearArray(a,20);
				HeapSort(a,20);
				printf("\n");
				printf("El arreglo ordenado es:\n");
				printArray(a,20);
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
  		arr[i] = rand()% 201 + 1;
	}
	printf("El arreglo a ordenar es:\n");
	printArray(arr,size);
	printf("\n");
}

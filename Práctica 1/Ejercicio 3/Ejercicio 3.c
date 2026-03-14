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
	int op,x=500,a[x];
	int c;
	int ni=0,ns=0;
	float ps,pi,is=0,ss=0;
	do{
		printf("*****Selecciona el algoritmo con el cual quieres ordenar tus datos:\n\t1) InsertionSort\n\t2) SelectionSort\n\t3) Salir\n");
		scanf("%d",&op);
		switch(op){
			case 1:
				printf("Haz seleccionado InsertionSort\n\n");
				crearArray(a,x);
				c=0;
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
				printf("\nHasta pronto\n\n");
				system("pause");
				break;
			default:
			printf("Opcion invalida. Selecciona otra opcion\n\n");
			system("pause");
			printf("\n");
		}
	}while(op != 3);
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

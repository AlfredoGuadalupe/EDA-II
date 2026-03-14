#include "ordenamientos.h"
#include "utilidades.h"
#include <stdio.h>

int selectionSort(int arreglo[], int n){
	int indiceMenor, i, j;
	int cif1=0,cif2=0;
	for (i=0; i<n-1; i++){
		indiceMenor=i;
		for(j = i+1; j<n; j++){
			if(arreglo[j]<arreglo[indiceMenor]){
				indiceMenor=j;
			}
			cif1 += 1;
		}
		if (i!=indiceMenor){
			swap(&arreglo[i],&arreglo[indiceMenor]);
			cif2 += 1;
		}
		cif1 += cif2;

		//printf("\nIteracion numero %d \n",i+1);
		//printArray(arreglo,n);
	}
	return cif1;
}


int insertionSort(int a[], int n){
	int i,j,k;
	int aux;
	int cw=0;

	for(i=1; i<n; i++){
		j=i;
		aux=a[i];
		while (j>0 && aux < a[j-1]){
			a[j] = a[j-1];
			j--;
			cw+=1;
		} 
		a[j]=aux;


		//printf("\nIteracion numero %d \n",i);
		//printArray(a,n);
	}
	return cw;
}

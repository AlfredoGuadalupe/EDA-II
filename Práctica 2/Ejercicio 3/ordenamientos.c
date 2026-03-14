#include "ordenamientos.h"
#include "utilidades.h"
#include <stdio.h>

int heapSize;

int selectionSort(int arreglo[], int n){
	int indiceMenor, i, j, c=0;
	for (i=0; i<n-1; i++){
		indiceMenor=i;
		for(j = i+1; j<n; j++){
			if(arreglo[j]<arreglo[indiceMenor]){
				indiceMenor=j;
			}
			c++;
		}
		if (i!=indiceMenor){
			swap(&arreglo[i],&arreglo[indiceMenor]);
			c++;
		}
		c++;
		//printf("\nIteracion numero %d \n",i+1);
		//printArray(arreglo,n);
	}
	return c;
}


int insertionSort(int a[], int n){
	int i,j,k;
	int aux;
	int c=0;

	for(i=1; i<n; i++){
		j=i;
		aux=a[i];
		while (j>0 && aux < a[j-1]){
			a[j] = a[j-1];
			j--;
			c++;
		}
		a[j]=aux;


		//printf("\nIteracion numero %d \n",i);
		//printArray(a,n);
	}
	return c;
}

int partition(int arr[], int low, int high, int *c){
	int pivot = arr[high];
	//printf("\nPivote: %d \n",pivot);
	int j,i = (low - 1);
	for(j = low; j <= high- 1; j++){
		if(arr[j] <= pivot){
			i++;
			swap(&arr[i],&arr[j]);
			(*c)++;
		}
		(*c)++;
	}
	swap(&arr[i + 1],&arr[high]);
	(*c)++;
	return (i + 1);
}

void quickSort(int arr[], int low, int high, int *c){
	if(low < high){
		int pi=partition(arr, low, high, c);
		//printSubArray(arr, low, pi-1);
		quickSort(arr, low, pi-1, c);
		//printSubArray(arr, pi+1, high);
		quickSort(arr, pi+1, high, c);
	}
}

int bubbleSort(int a[], int size){
	int i,j,n,con,x=0;
	n=size;
	for(i=n-1; i>0; i--){
		con=0;
		for(j=0; j<i; j++){
			if(a[j]>a[j+1]){
				swap(&a[j],&a[j+1]);
				con++;
				x++;
			}
			x++;
		}
		if(con==0){
			i = 0;
		}
	}
	return x;
}

int HeapSort(int* A, int size, int *c){
	BuildHeap(A,size,c);
  	int i;
  	for(i = size - 1; i > 0; i--){
    	swap(&A[0],&A[heapSize]);
		(*c)++;     
      	heapSize--;
      	//printf("Iteracion HS: \n");
  		//printArray(A,size);
		Heapify(A, 0,size,c);
	}
}

void Heapify(int* A, int i, int size, int *c)
{
	int l = 2 * i + 1;
	int r = 2 * i + 2;
	int largest;

	if(l <= heapSize && A[l] > A[i])
    	largest = l;
  	else
    	largest = i;
    (*c)++;
  	if(r <= heapSize && A[r] > A[largest])
    	largest = r;
    (*c)++;
  	if(largest != i){
    	swap(&A[i],&A[largest]);
    	(*c)++;
    	//printArray(A,size);
    	Heapify(A, largest,size,c);
     }
    (*c)++;
      
}

void BuildHeap(int* A, int size, int *c){
	heapSize = size - 1;
  	int i;
  	for(i = (size - 1) / 2; i >= 0; i--){
		Heapify(A, i,size,c);
  	}
	//printf("Termin%c de construir el HEAP \n",162);
}

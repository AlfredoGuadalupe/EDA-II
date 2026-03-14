#include <stdlib.h>
#include <stdio.h>
#include "utilidades.h"

void printArray(int arr[],int size){
	int i;
  	for (i=0; i < size; i++)
       	printf("%d ", arr[i]);
}

void Insertar(pNodo *primero, pNodo *ultimo, int v) {
	pNodo nuevo;
	
	nuevo = (pNodo)malloc(sizeof(tipoNodo));
	if(nuevo != NULL){
		nuevo->valor = v;
		nuevo->siguiente = NULL;
		
 		if(*ultimo) 
    		(*ultimo)->siguiente = nuevo;
   		*ultimo = nuevo; 
   		if(!*primero) 
    		*primero = nuevo; 
	}else{
		printf("No se pudo reservar memoria\n");
	}
	
}

int Eliminar(pNodo *primero, pNodo *ultimo) {
	pNodo nodo;
	int v;

	nodo = *primero;
	if(!nodo) 
    	return 0; 
	*primero = nodo->siguiente;  
	v = nodo->valor;
	free(nodo);
	if(!*primero) 
    	*ultimo = NULL;

	return v;
}

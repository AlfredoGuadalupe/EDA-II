#include <stdio.h>
#include "ordenamientos.h"
#include "utilidades.h"

int main() {
	int op;
	do{
		printf("*****Selecciona el algoritmo con el cual quieres ordenar tus datos:\n\t1) CountingSort\n\t2) RadixSort\n\t3) Salir\n");
		scanf("%d",&op);
		switch(op){
			case 1:
				countingSort();
				system("pause");
				printf("\n");
				break;
			case 2:
				radixSort();
				system("pause");
				printf("\n");
				break;
			case 3:
				printf("Adios\n");
				system("pause");
				printf("\n");
				break;
			default:
				printf("Opci%cn invalida\n",162);
				system("pause");
				break;
		}
	}while(op != 3);
	return 0;
}

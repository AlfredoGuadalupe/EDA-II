#include <stdio.h>
#include "ordenamientos.h"
#include "utilidades.h"

void countingSort(){
	srand(time(NULL));
	int i,arr[15],a2[10],a3[15];
	printf("Ingresa los elementos a ordenar:\n");
	for(i = 0; i < 15; i++){
		scanf("%d",&arr[i]);
		if(arr[i]<20 || arr[i]>29){
			printf("El numero %d esta fuera del rango ingresa otro: ",arr[i]);
			i--;
		}
		//esta linea es por si se desea que el llenado sea aleatorio, para eso se deben comentar las instrucciones del scan y el if
		//arr[i]=rand()%9 +20;
	}
	//esta linea es por si se quiere mostrar el arreglo a ordenar en caso de usar el llenado aleatorio
	//printArray(arr,15);
	for(i=0; i < 10; i++)
		a2[i]=0;
	printf("\n\nEl arreglo de la cuenta es: { ");
	for(i = 0; i < 15; i++){
		if(arr[i] == 20)
			a2[0]++;
		if(arr[i] == 21)
			a2[1]++;
		if(arr[i] == 22)
			a2[2]++;
		if(arr[i] == 23)
			a2[3]++;
		if(arr[i] == 24)
			a2[4]++;
		if(arr[i] == 25)
			a2[5]++;
		if(arr[i] == 26)
			a2[6]++;
		if(arr[i] == 27)
			a2[7]++;
		if(arr[i] == 28)
			a2[8]++;
		if(arr[i] == 29)
			a2[9]++;
		//aqui estan las instrucciones que muestran al arreglo de la cuenta cada que le realiza una modificación.
		//printArray(a2,10);
		//printf("}\n{");
	}
	printArray(a2,10);
	printf("}\nLa suma del arreglo es: {");
	for(i=0; i < 10; i++){
		if(i != 0){
			a2[i]+=a2[i-1];
		}
		//aqui se muestra al arreglo de la cuenta cada que se hace la suma de la posición anterior
		//printArray(a2,10);
		//printf("}\n{ ");
	}
	printArray(a2,10);
	for(i=0; i < 15; i++)
		a3[i]=0;
	printf("}\n\nLos numeros ingresados ya ordenados serian: { ");
	for(i = 15-1; i >= 0; i--){
		if(arr[i] == 20){
			a2[0]--;
			a3[a2[0]]=20;
		}
		if(arr[i] == 21){
			a2[1]--;
			a3[a2[1]]=21;
		}
		if(arr[i] == 22){
			a2[2]--;
			a3[a2[2]]=22;
		}
		if(arr[i] == 23){
			a2[3]--;
			a3[a2[3]]=23;
		}
		if(arr[i] == 24){
			a2[4]--;
			a3[a2[4]]=24;
		}
		if(arr[i] == 25){
			a2[5]--;
			a3[a2[5]]=25;
		}
		if(arr[i] == 26){
			a2[6]--;
			a3[a2[6]]=26;
		}
		if(arr[i] == 27){
			a2[7]--;
			a3[a2[7]]=27;
		}
		if(arr[i] == 28){
			a2[8]--;
			a3[a2[8]]=28;
		}
		if(arr[i] == 29){
			a2[9]--;
			a3[a2[9]]=29;
		}
		//aqui estan las instrucciones que muestran al arreglo 3 cada que se guarda un número
		//printArray(a3,15);
		//printf("}\n{ ");
	}
	printArray(a3,15);
	printf("}\n");
}

void radixSort(){
	int i,j,a,arr[10]; //= {41,2434,112,304,22,104,3120,24,322,44}
	pNodo p0=NULL,u0=NULL,p1=NULL,u1=NULL,p2=NULL,u2=NULL,p3=NULL,u3=NULL,p4=NULL,u4=NULL;
	printf("Ingresa los elementos a ordenar:\n");
	for(i = 0; i < 10; i++){
		scanf("%d",&arr[i]);
	}
	a=1;
	for(j=0;j<4;j++){
		for(i = 0; i < 10; i++){
			if(arr[i]%(a*10) >= 0 && arr[i]%(a*10) < 1*a)
				Insertar(&p0,&u0,arr[i]);
			if(arr[i]%(a*10)  >= 1*a && arr[i]%(a*10) < 2*a)
				Insertar(&p1,&u1,arr[i]);
			if(arr[i]%(a*10) >= 2*a && arr[i]%(a*10) < 3*a)
				Insertar(&p2,&u2,arr[i]);
			if(arr[i]%(a*10) >= 3*a && arr[i]%(a*10) < 4*a)
				Insertar(&p3,&u3,arr[i]);
			if(arr[i]%(a*10) >= 4*a && arr[i]%(a*10) < 5*a)
				Insertar(&p4,&u4,arr[i]);
		}
		i=0;
		while(u0 != NULL){
			arr[i] = Eliminar(&p0,&u0);
			i++;
		}
		while(u1 != NULL){
			arr[i] = Eliminar(&p1,&u1);	
			i++;
		}
		while(u2 != NULL){
			arr[i] = Eliminar(&p2,&u2);
			i++;
		}
		while(u3 != NULL){
			arr[i] = Eliminar(&p3,&u3);
			i++;
		}
		while(u4 != NULL){
			arr[i] = Eliminar(&p4,&u4);
			i++;
		}
		a *= 10;
		printf("\nLa lista de la iteraci%cn %d es: { ",162,j+1);
		printArray(arr,10);
		printf("}");
	}
	printf("\n\nLa lista ordenada es: { ");
	printArray(arr,10);
	printf("}\n");
}

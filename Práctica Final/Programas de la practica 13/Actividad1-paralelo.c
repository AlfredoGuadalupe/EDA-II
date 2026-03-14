#include <stdio.h>
#include <stdlib.h>
#include <time.h>
#include <omp.h>

void llenarMat(int a[400][400] ,int NRA, int NCA);

int main(){
	int NCA=400,NRA=400,NCB=400,NRB=400;
	int max, a[NRA][NCA],b[NRA][NCB],c[NRA][NCB];
	clock_t tiempo_inicio, tiempo_final;
	double segundos;

	llenarMat(a,NRA,NCA);
	llenarMat(b,NRB,NCB);

	int i,j,k;

	tiempo_inicio = clock();
	#pragma omp parallel for private(j,k)
	for(i=0; i<NRA; i++){
		for(j=0; j<NCB; j++){
			c[i][j]=0;
			for(k=0; k<NCA; k++){
				c[i][j] += a[i][k] * b[k][j];
			}
		}
	}

	tiempo_final = clock();
	segundos = (double)(tiempo_final - tiempo_inicio) / CLOCKS_PER_SEC;

	printf("Tiempo: %f segundos\n",segundos);

	return 0;
}

void llenarMat(int a[400][400] ,int NRA, int NCA){
	int i,j;
	for(i=0;i<NRA;i++){
		for(j=0;j<NCA;j++){
			a[i][j]=rand()%10;
		}
	}
}
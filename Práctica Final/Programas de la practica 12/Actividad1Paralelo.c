#include <stdio.h>
#include <stdlib.h>
#include <math.h>
#include <omp.h>

void llenaArreglo(int *a, int n);
int buscaMaximo(int *a, int n);

int main(){
	int max, *a,n=10;

	a=(int *)malloc(sizeof(int)*n);

	llenaArreglo(a,n);

	printf("El maximo es: %d\n", buscaMaximo(a,n));
	return 0;
}

void llenaArreglo(int *a, int n){
	int i;
	for(i=0;i<n;i++)
	{
		a[i]=rand()%n;
		printf("%d\t", a[i]);
	}
	printf("\n");
}

int buscaMaximo(int *a, int n){
	int max,i;
	max = a[0];
	#pragma omp parallel for
	for(i=1;i<n;i++){
		if(a[i]>max){
			#pragma omp critical
			{
				if(a[i]>max)
					max=a[i];
			}
		}
	}
	return max;
}
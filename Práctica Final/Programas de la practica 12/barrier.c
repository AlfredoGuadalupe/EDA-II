#pragma omp parallel shared(A,B,C)
{
	realizaUnTrabajo(A,B);
	printf("Procesando A y B\n");

	#pragma omp barrier	//esperan
	
	realizaUnTrabajo(B,C);
	printf("Procesando A y B\n");
}
#pragma omp parallel sections
{
	#pragma omp section
		v=alfa();
	#pragma omp section
		w=beta();
	#pragma omp section
		y=delta();
}
x=gama(v,w);
printf("%6.2f\n", epsilon(x,y));
#pragma omp parallel 
{
	#pragma omp sections
	{
		#pragma omp section
			v=alfa();
		#pragma omp section
			w=beta();
	}
	#pragma omp sections
	{
		#pragma omp section
			x=gama(v,w);
		#pragma omp section
			y=delta();
	}
}
printf("%6.2f\n", epsilon(x,y));
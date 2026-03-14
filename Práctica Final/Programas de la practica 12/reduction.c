double prodpunto(double *a, double *b, int n){
	double res=0;
	int i;

	#pragma omp parallel for reduction(+:res)
	for(i=0;i<n;i++){
		res+=a[i]*b[i];
	}
	return res;
}
#pragma omp parallel for private(j,k)
for(i=0; i<NRA; i++){
	for(j=0; j<NCB; j++){
		c[i][j]=0;
		for(k=0; k<NCA; k++){
			c[i][j] += a[i][k] * b[k][j];
		}
	}
}
#pragma omp parallel
{
	todosRalizanUnasActividades();
	#pragma omp single
	{
		ActividadE/S();
	}	//Hilos esperan
	RealizanMasActividades();
}
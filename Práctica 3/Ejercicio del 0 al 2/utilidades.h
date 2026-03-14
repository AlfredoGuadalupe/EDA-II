typedef struct nodo{
   int valor;
   struct nodo *siguiente;
} tipoNodo;

typedef tipoNodo *pNodo;

typedef struct cola{
    pNodo primero;
    pNodo ultimo;
} Cola;


void Insertar(pNodo *primero, pNodo *ultimo, int v);
int Eliminar(pNodo *primero, pNodo *ultimo);
void printArray(int arr[],int size);

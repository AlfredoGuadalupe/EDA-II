package practica4_alcantaraalfredo;

import java.util.List;

/**
 *
 * @author Spide
 */

public class BusquedaBinaria{
    void busquedaBinaria(List<Integer> lista, int x){
        int izq=0, der = lista.size()-1, medio,c=0;
        int i,d;
        while(izq <= der){
            medio = (der+izq)/2;
            if(x == lista.get(medio)){
                c++;
                i = medio - 1;
                d = medio + 1;
                while(i >= 0 && lista.get(i) == x){
                    c++;
                    i--;
                }
                while(d < lista.size() && lista.get(d) == x){
                    c++;
                    d++;
                }
                break;
            }
            if(x < lista.get(medio))
                der = medio - 1;
            if(x > lista.get(medio))
                izq = medio+1;
        }
        if(c != 0){
            if(c == 1)
                System.out.println("El numero "+x+" aparece "+c+" vez");
            else
                System.out.println("El numero "+x+" aparece "+c+" veces");
        }
        else
            System.out.println("El numero "+x+" no esta en la lista");
    }
}

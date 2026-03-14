package practica4_alcantaraalfredo;

import java.util.List;

/**
 *
 * @author Spide
 */
public class Auto {
    String matricula;
    int modelo;
    String marca;
    
    public void arrancar(){
        System.out.println("Enciendo sin problemas");
    }
    
    public void descompueso(){
        System.out.println("Llevame al taller, necesito reparaciones");
    }
    
}

class BusquedaLineal{
    static void busquedaLineal(List<Auto> lista, int x, String s){
        Auto a;
        System.out.println("Autos marca "+s);
        for(int i=0; i < lista.size(); i++){
            a = lista.get(i);
            if(a.marca.equals(s)){
                System.out.println("Marca: "+a.marca+"\tModelo: "+a.modelo+"\tMatricula: "+a.matricula);
            }
        }
        System.out.println(" ------ \nAutos modelo "+x);
        for(int i=0; i < lista.size(); i++){
            a = lista.get(i);
            if(a.modelo == x){
                System.out.println("Marca: "+a.marca+"\tModelo: "+a.modelo+"\tMatricula: "+a.matricula);
            }
        }
        System.out.println(" ------ \n");
    }
    static void imprimirAutos(List<Auto> lista){
        int i = 1;
        for(Auto var : lista){
            System.out.println(" Auto "+i);
            System.out.println("Marca: "+var.marca+"\tModelo: "+var.modelo+"\tMatricula: "+var.matricula);
            System.out.println(" *** ");
            i++;
        }
        System.out.println( );
    }
}

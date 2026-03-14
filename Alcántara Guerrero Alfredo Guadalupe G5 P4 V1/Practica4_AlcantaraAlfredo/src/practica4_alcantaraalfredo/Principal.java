package practica4_alcantaraalfredo;

/**
 *
 * @author Spide
 */
import java.util.LinkedList;
import java.util.List;
import java.util.HashMap;


public class Principal {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
	List<Integer> lista1 = new LinkedList<>();
        BusquedaBinaria conteo = new BusquedaBinaria();
        
	lista1.add(15);
	lista1.add(12);
	lista1.add(20);
	lista1.add(29);
	lista1.add(31);
	lista1.add(1);
	lista1.add(80);

	System.out.println(" Estado 1 ");
	imprimirLista(lista1);
	System.out.println(" *** ");

	lista1.add(2, 300);
	lista1.add(4, 500);
	lista1.add(5, 700);

	System.out.println(" Estado 2 ");
	imprimirLista(lista1);
	System.out.println(" *** ");

	lista1.set(1, 14);
	lista1.set(2, 16);
	lista1.set(7, 18);

	System.out.println(" Estado 3 ");
	imprimirLista(lista1);
	System.out.println(" *** ");

	List<Integer> lista2, lista3;
	lista2 = lista1.subList(2,4);
	lista3 = lista1.subList(2,4);
	imprimirLista(lista2);
	System.out.println(" *** ");
	imprimirLista(lista3);
	System.out.println(lista1.equals(lista2));
        
        System.out.println("**Removiendo elementos de una lista**");
        lista1.remove(2);
        lista1.remove(4);
        
        System.out.println(" Estado 4 ");
	imprimirLista(lista1);
	System.out.println(" *** ");
        
        System.out.println("**Comprobando si una lista esta vacia o no**");
        List<Integer> lista4 = new LinkedList<>();
        lista4.addAll(lista1);
        System.out.println(" Segunda lista ");
        System.out.println(lista4.isEmpty());
        imprimirLista(lista4);
        lista4.clear();
        System.out.println(lista4.isEmpty());
        imprimirLista(lista4);
	System.out.println(" *** ");
        
        System.out.println("**Buscando elementos en una lista**");
        System.out.println(" Lista inicial ");
        imprimirLista(lista1);
        listaBusca(lista1,2);
        listaBusca(lista1,500);
        listaBusca(lista1,21);
        listaBusca(lista1,26);
        System.out.println(" *** ");
        
        System.out.println("\n\t**Busqueda Binaria de elementos en una lista(ejercicio 2)**");
        lista4.add(1);
        lista4.add(2);
        lista4.add(3);
        lista4.add(4);
        lista4.add(4);
        lista4.add(5);
        lista4.add(5);
        imprimirLista(lista4);
        conteo.busquedaBinaria(lista4,2);
        conteo.busquedaBinaria(lista4, 0);
        conteo.busquedaBinaria(lista4, 5);
        
        System.out.println("\n\t**Busqueda lineal en una lista de autos (ejercicio 3)**");
        List<Auto> listaA = new LinkedList<>();
        Auto auto1 = new Auto();
        Auto auto2 = new Auto();
        Auto auto3 = new Auto();
        Auto auto4 = new Auto();
        Auto auto5 = new Auto();
        
        auto1.marca="Ford";
        auto2.marca="Nissan";
        auto3.marca="Toyota";
        auto4.marca="Ford";
        auto5.marca="Toyota";
        auto1.modelo=2009;
        auto2.modelo=2020;
        auto3.modelo=2020;
        auto4.modelo=2010;
        auto5.modelo=2019;
        auto1.matricula="AKD2JD";
        auto2.matricula="AD2JFE";
        auto3.matricula="ALDC1X";
        auto4.matricula="CNI192";
        auto5.matricula="CJH12K";
        
        listaA.add(auto1);
        listaA.add(auto2);
        listaA.add(auto3);
        listaA.add(auto4);
        listaA.add(auto5);
        
        BusquedaLineal.imprimirAutos(listaA);
        BusquedaLineal.busquedaLineal(listaA, 2007, "Ford");
        BusquedaLineal.busquedaLineal(listaA, 2009, "Nissan");
        BusquedaLineal.busquedaLineal(listaA, 2020, "Toyota");
        BusquedaLineal.busquedaLineal(listaA, 2000, "Chevrolet");
        
        HashMap<Integer,String> tablaHash = new HashMap<>();
        System.out.println("\n\t**Tablas Hash en java (ejercicio 4)**");
        tablaHash.put(317218321,"Alcantara Gonzalez Raul");
        tablaHash.put(372383621,"Antuna Rodriguez Brandon");
        tablaHash.put(328194625,"Cicilia Martinez Susana");
        System.out.println(tablaHash);
        
        System.out.println("containsKey: "+tablaHash.containsKey(317218321));
        
        System.out.println("containsValue: "+tablaHash.containsValue("Antuna Rodriguez Brandon"));
        
        HashMap<Integer,String> tablaHash2 = new HashMap<>();
        tablaHash2.putAll(tablaHash);
        System.out.println("equals: "+tablaHash.equals(tablaHash2));
        
        System.out.println("get: "+tablaHash.get(317218321));
        
        tablaHash.put(1249201263,"Guerrero Guzman Maria");
        System.out.println("put: \n"+tablaHash);
        
        tablaHash.remove(328194625);
        System.out.println("remove: \n"+tablaHash);
        
        System.out.println("size: "+tablaHash.size());
        
        System.out.println("\n\t**Lista de listas (ejercicio 5)**");
        Encadenamiento.ListaL();
    }
        
    public static void imprimirLista(List<Integer> listaPrint){
        for(Integer var : listaPrint){
            System.out.print(var+" ");
        }
        System.out.println( );
    }
    
    public static void listaBusca(List<Integer> listaContains, int a){
        if(listaContains.contains(a)){
            System.out.println(a+" esta en la lista");
        }else{
            System.out.println(a+" no esta en la lista");
        }
    }
}
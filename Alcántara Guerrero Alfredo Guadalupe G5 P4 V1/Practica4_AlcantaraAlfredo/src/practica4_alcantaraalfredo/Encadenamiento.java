package practica4_alcantaraalfredo;

import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author Spide
 */
public class Encadenamiento {
    static void ListaL(){
        Scanner teclado = new Scanner(System.in);
        List<List> listaL = new LinkedList<>();
        List<Integer> lista1 = new LinkedList<>();
        List<Integer> lista2 = new LinkedList<>();
        List<Integer> lista3 = new LinkedList<>();
        List<Integer> lista4 = new LinkedList<>();
        List<Integer> lista5 = new LinkedList<>();
        List<Integer> lista6 = new LinkedList<>();
        List<Integer> lista7 = new LinkedList<>();
        List<Integer> lista8 = new LinkedList<>();
        List<Integer> lista9 = new LinkedList<>();
        List<Integer> lista10 = new LinkedList<>();
        List<Integer> lista11 = new LinkedList<>();
        List<Integer> lista12 = new LinkedList<>();
        List<Integer> lista13 = new LinkedList<>();
        List<Integer> lista14 = new LinkedList<>();
        List<Integer> lista15 = new LinkedList<>();
        
        listaL.add(lista1);
        listaL.add(lista2);
        listaL.add(lista3);
        listaL.add(lista4);
        listaL.add(lista5);
        listaL.add(lista6);
        listaL.add(lista7);
        listaL.add(lista8);
        listaL.add(lista9);
        listaL.add(lista10);
        listaL.add(lista11);
        listaL.add(lista12);
        listaL.add(lista13);
        listaL.add(lista14);
        listaL.add(lista15);
        
        int i,a,b;
        do{
            System.out.println("Selecciona una opcion:\n\t1)Añadir un elemento\n\t2)Salir");
            i = teclado.nextInt();
            switch(i){
                case 1:
                    System.out.println("Ingresa un entero");
                    a=teclado.nextInt();
                    b = (int) (Math.random() * (15) + 1);
                    if(b==1)
                        lista1.add(a);
                    if(b==2)
                        lista2.add(a);
                    if(b==3)
                        lista3.add(a);
                    if(b==4)
                        lista4.add(a);
                    if(b==5)
                        lista5.add(a);
                    if(b==6)
                        lista6.add(a);
                    if(b==7)
                        lista7.add(a);
                    if(b==8)
                        lista8.add(a);
                    if(b==9)
                        lista9.add(a);
                    if(b==10)
                        lista10.add(a);
                    if(b==11)
                        lista11.add(a);
                    if(b==12)
                        lista12.add(a);
                    if(b==13)
                        lista13.add(a);
                    if(b==14)
                        lista14.add(a);
                    if(b==15)
                        lista15.add(a);
                    imprimirL(listaL);
                    break;
                case 2:
                    System.out.println("Hasta pronto");
                    break;
                default: System.out.println("Opcion invalida");
            }
        }while(i != 2);
    }
    
    static void imprimirL(List<List> lista){
        int i = 1;
        System.out.println("Lista de listas {");
        for(List var : lista){
            System.out.println(" Lista "+i);
            System.out.println(var);
            System.out.println(" *** ");
            i++;
        }
        System.out.print("}\n");
    }
}
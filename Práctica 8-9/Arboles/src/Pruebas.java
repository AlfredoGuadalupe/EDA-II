/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

import java.util.Scanner;

/**
 *
 * @author Edgar
 */
public class Pruebas {
    
    public static void main(String args[]){
        Scanner teclado = new Scanner(System.in);
        /*ArbolBin arbol;
        
        Nodo n7 = new Nodo(7);
        Nodo n9 = new Nodo(9);
        Nodo n1 = new Nodo(1,n7,n9);
        Nodo n15 = new Nodo(15);
        Nodo n8 = new Nodo(8);
        Nodo n4 = new Nodo(4);
        Nodo n2 = new Nodo(2);
        Nodo n16 = new Nodo(16);
        Nodo n3 = new Nodo(3);
        
        arbol = new ArbolBin(n1);
        arbol.add(n7,n15,0);
        arbol.add(n7,n8,1);
        arbol.add(n9,n4,0);
        arbol.add(n9,n2,1);
        arbol.add(n15,n16,1);
        arbol.add(n8,n3,0);
        arbol.breadthFrist();*/
        
        /*System.out.println();
        
        //Ejercicio 1 inciso c
        ArbolBin arbol2;
        
        Nodo n4_1 = new Nodo(4);
        Nodo n9_1 = new Nodo(9);
        Nodo n8_1 = new Nodo(8);
        Nodo n1_1 = new Nodo(1);
        Nodo n3_1 = new Nodo(3);
        Nodo n7_1 = new Nodo(7);
        Nodo n2_1 = new Nodo(2);
        Nodo n10_1 = new Nodo(10);
        
        arbol2 = new ArbolBin(n4_1);
        arbol2.add(n4_1, n9_1, 0);
        arbol2.add(n4_1, n8_1, 1);
        arbol2.add(n9_1, n1_1, 0);
        arbol2.add(n9_1, n3_1, 1);
        arbol2.add(n8_1, n2_1, 0);
        arbol2.add(n8_1, n10_1, 1);
        arbol2.add(n3_1, n7_1, 1);
        arbol2.breadthFrist();
        System.out.println();*/
        
        //inciso d
        /*System.out.print("Eliminando a 4: ");
        Nodo nn = arbol2.remove(n4_1);
        arbol2.breadthFrist();
        System.out.println();
        System.out.print("Eliminando a 3: ");
        nn = arbol2.remove(n3_1);
        arbol2.breadthFrist();
        System.out.println();
        System.out.print("Eliminando a 10: ");
        nn=arbol2.remove(n10_1);
        arbol2.breadthFrist();
        System.out.println();*/
        
        //inciso e
        /*Nodo b = arbol2.search(arbol2.root,12);
        if(b!=null && b.valor==12){
            System.out.println("El nodo "+12+" si esta en el arbol");
        }else{
            System.out.println("El nodo "+12+" no esta en el arbol");
        }
        b=arbol2.search(arbol2.root,7);
        if(b!=null && b.valor==7){
            System.out.println("El nodo "+7+" si esta en el arbol");
        }else{
            System.out.println("El nodo "+7+" no esta en el arbol");
        }*/
        
        //ejercicio 3
        /*System.out.print("Recorrido PreOrden: ");
        arbol2.PreOrden(arbol2.root);
        System.out.println();
        System.out.print("Recorrido InOrden: ");
        arbol2.InOrden(arbol2.root);
        System.out.println();
        System.out.print("Recorrido PostOrden: ");
        arbol2.PostOrden(arbol2.root);
        System.out.println();*/
        
        /*ArbolBinBusq arbol3;
        Nodo n20_3 = new Nodo(20);
        Nodo n30_3 = new Nodo(30);
        Nodo n40_3 = new Nodo(40);
        Nodo n12_3 = new Nodo(12);
        Nodo n1_3 = new Nodo(1);
        Nodo n7_3 = new Nodo(7);
        Nodo n33_3 = new Nodo(33);
        Nodo n23_3 = new Nodo(23);
        Nodo n47_3 = new Nodo(47);
        Nodo n8_3 = new Nodo(8);
        Nodo n55_3 = new Nodo(55);
        Nodo n32_3 = new Nodo(32);
        Nodo n24_3 = new Nodo(24);
        Nodo n27_3 = new Nodo(27);
        
        arbol3 = new ArbolBinBusq(n20_3);
        arbol3.add(arbol3.root,n30_3,0);
        arbol3.add(arbol3.root,n40_3,0);
        arbol3.add(arbol3.root,n12_3,0);
        arbol3.add(arbol3.root,n1_3,0);
        arbol3.add(arbol3.root,n7_3,0);
        arbol3.add(arbol3.root,n33_3,0);
        arbol3.add(arbol3.root,n23_3,0);
        arbol3.add(arbol3.root,n47_3,0);
        arbol3.add(arbol3.root,n8_3,0);
        arbol3.add(arbol3.root,n55_3,0);
        arbol3.add(arbol3.root,n32_3,0);
        arbol3.add(arbol3.root,n24_3,0);
        arbol3.add(arbol3.root,n27_3,0);
        arbol3.breadthFrist();
        System.out.println();
        
        arbol3.remove(n23_3);
        System.out.println();
        arbol3.breadthFrist();
        arbol3.remove(n30_3);
        System.out.println();
        arbol3.breadthFrist();
        arbol3.remove(n55_3);
        System.out.println();
        arbol3.breadthFrist();
        arbol3.remove(n40_3);
        System.out.println();
        arbol3.breadthFrist();*/
        
        ArbolBin a1 = new ArbolBin();
        ArbolBinBusq a2 = new ArbolBinBusq();
        BTree a3 = new BTree(0);
        int op=-1;
        do{
            System.out.println("Con que tipo de arbol deseas trabajar:\n 1)Arboles"
                    + " binarios\n 2)Arboles binarios de busqueda\n 3)Arboles b\n 4)Salir");
            System.out.print("Opcion: ");
            op=teclado.nextInt();
            switch(op){
                case 1:
                    System.out.println();
                    a1.menu();
                    break;
                case 2:
                    System.out.println();
                    a2.menu();
                    break;
                case 3:
                    System.out.println();
                    a3.menu(a3);
                    break;
                case 4:
                    System.out.println("Adios");
                    break;
                default:
                    System.out.println("Opcion invalida\n");
                    break;
            }
        }while(op!=4);
    }
    
}

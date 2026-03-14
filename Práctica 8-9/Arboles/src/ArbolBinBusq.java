
import java.util.Scanner;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Alfredo Guadalupe Alcántara Guerrero
 */
public class ArbolBinBusq extends ArbolBin{
    public ArbolBinBusq(){
        root=null;
    }
    
    public ArbolBinBusq(int val){
        root=new Nodo(val);
    }
    
    public ArbolBinBusq(Nodo root){
        this.root=root;
    }
    
    @Override
    public void add(Nodo padre,Nodo hijo,int lado){
        Nodo ref;
        ref=search(padre,hijo.valor);
        if(hijo.valor<ref.valor){
            ref.setIzq(hijo);
        }else{
            ref.setDer(hijo);
        }        
    }
    
    @Override
    public Nodo search(Nodo r,int v){
        if(r!=null){
            if(r.izq!=null && v<r.valor){
                r=r.izq;
                r=search(r,v);
            }else if(r.der!=null && v>r.valor){
                r=r.der;
                r=search(r,v);
            }
        }
        return r;
    }
    
    @Override
    public Nodo remove(Nodo r){
        Nodo ref=null;
        if(r!=null){
            if(r.der==null && r.izq==null){
                if(r!=root){
                    Nodo a=root;
                    while(a.der!=r && a.izq!=r){
                        if(a.izq!=null && r.valor<a.valor){
                            a=a.izq;
                        }else if(a.der!=null && r.valor>a.valor){
                            a=a.der;
                        }else if(r.valor==a.valor && a!=r){
                            if(a.izq!=null){
                                a=a.izq;
                            }else{
                                a=a.der;
                            }
                        }
                    }
                    if(a.izq==r){
                        a.izq=null;
                    }else if(a.der==r)
                        a.der=null;
                }else{
                    root=null;
                }
            }else{
                if(r.izq!=null){
                    ref=r.izq;
                    while(ref.der!=null){
                        ref=ref.der;
                    }
                    r.valor=ref.valor;
                    ref = remove(ref);
                    return r;
                }else{
                    ref=r.der;
                    while(ref.izq!=null){
                        ref=ref.izq;
                    }
                    r.valor=ref.valor;
                    ref = remove(ref);
                    return r;
                }
            }
        }
        return null;
    }
    
    @Override
    public void menu(){
        Scanner in = new Scanner(System.in);
        int op=-1;
        do{
            System.out.println("\t2.Arboles binarios de busqueda\n\t 1)Crear arbol "
                + "\n\t 2)Agregar dato\n\t 3)Elimnar dato\n\t 4)Buscar\n\t "
                + "5)Imprimir árbol (BFS)\n\t 6)Salr");
            System.out.print("\t Opcion: ");
            op=in.nextInt();
            switch(op){
                case 1:
                    System.out.print("Ingresa la raiz: ");
                    root=new Nodo(in.nextInt());
                    System.out.println();
                    break;
                case 2:
                    if(root!=null){
                        System.out.print("Agregar: ");
                        Nodo n = new Nodo(in.nextInt());
                        int lado=-1;
                        add(root,n,lado);
                    }else{
                        System.out.println("Primero debes crear un arbol");
                    }
                    System.out.println();
                    break;
                case 3:
                    Nodo e;
                    if(root!=null){
                        System.out.print("Eliminar: ");
                        int nodo=in.nextInt();
                        e = search(root,nodo);
                        if(e!=null && e.valor==nodo)
                            remove(e);
                        else
                            System.out.println("El nodo "+nodo+" no existe en el arbol");
                    }else{
                        System.out.println("Primero debes crear un arbol");
                    }
                    System.out.println();
                    break;
                case 4:
                    if(root!=null){
                        System.out.print("Buscar: ");
                        int valor=in.nextInt();
                        Nodo b = search(root,valor);
                        if(b.valor==valor)
                            System.out.println(valor+" si esta en el arbol");
                        else
                            System.out.println(valor+" no esta en el arbol");
                    }else{
                        System.out.println("Primero debes crear un arbol");
                    }
                    System.out.println();
                    break;
                case 5:
                    System.out.print("El arbol es: ");
                    breadthFrist();
                    System.out.println("\n");
                    break;
                case 6:
                    System.out.println("Regresando al menu principal...\n");
                    break;
                default:
                    System.out.println("Opcion invalida\n");
                    break;
            }
        }while(op!=6);
    }
}
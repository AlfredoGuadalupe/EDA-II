
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Edgar
 */
public class ArbolBin {
    Nodo root;
    
    public ArbolBin(){
        root=null;
    }
    
    public ArbolBin(int val){
        root=new Nodo(val);
    }
    
    public ArbolBin(Nodo root){
        this.root=root;
    }
    
    public void add(Nodo padre, Nodo hijo, int lado){
	if(lado==0)
            padre.setIzq(hijo);
	else
            padre.setDer(hijo);
    }
    
    protected void visit(Nodo n){
        System.out.print(n.valor+" ");
    }	
    
    public void breadthFrist(){
        Nodo r = root;
	Queue<Nodo> queue = new LinkedList();
	if(r!=null){
            queue.add(r);
            while(!queue.isEmpty()){
                r = (Nodo)queue.poll();
		visit(r);
		if(r.izq!=null)
                    queue.add(r.izq);
		if(r.der!=null)
		queue.add(r.der);
            }
	}
    }
    
    public Nodo remove(Nodo r){
        if(r.der==null && r.izq==null){
            if(r!=root){
                Nodo l = root;
                Queue<Nodo> queue = new LinkedList();
                queue.add(l);
                while(!queue.isEmpty()){
                    l = (Nodo)queue.poll();
                        if(l.izq!=null){
                        if(l.izq.valor==r.valor && l.izq==r)
                            break;
                        else
                            queue.add(l.izq);
                    }
                    if(l.der!=null){
                        if(l.der.valor==r.valor && l.der==r)
                            break;
                        else
                            queue.add(l.der);    
                    }
                }
                if(l.izq!=null && l.izq.valor==r.valor)
                    l.izq=null;
                if(l.der!=null && l.der.valor==r.valor)
                    l.der=null;
            }else{
                root=null;
            }
        }else{
            if(r.izq!=null){
                r.valor=r.izq.valor;
                r=r.izq;
                r = remove(r);
                return r;
            }else{
                r.valor=r.der.valor;
                r=r.der;
                r = remove(r);
                return r;
            }
        }
        return null;
    }
    
    public Nodo search(Nodo r,int v){
	Queue<Nodo> queue = new LinkedList();
	if(r!=null){
            queue.add(r);
            while(r.valor!=v && !queue.isEmpty()){
                r = (Nodo)queue.poll();
		if(r.izq!=null)
                    queue.add(r.izq);
		if(r.der!=null)
                    queue.add(r.der);
            }
            if(r.valor!=v){
                return null;
            }
	}
        return r;
    }
    
    public void PreOrden(Nodo r){
	if(r!=null){
            visit(r);
            if(r.izq!=null)
                PreOrden(r.izq);
            if(r.der!=null)
                PreOrden(r.der);
	}
    }
    
    public void InOrden(Nodo r){
	if(r!=null){
            if(r.izq!=null)
                InOrden(r.izq);
            visit(r);
            if(r.der!=null)
                InOrden(r.der);
	}
    }
    
    public void PostOrden(Nodo r){
	if(r!=null){
            if(r.izq!=null)
                PostOrden(r.izq);
            if(r.der!=null)
                PostOrden(r.der);
            visit(r);
	}
    }
    
    public void menu(){
        Scanner in = new Scanner(System.in);
        int op=-1;
        do{
            System.out.print("\t1.Arboles binarios\n\t 1)Crear arbol "
                + "\n\t 2)Agregar dato\n\t 3)Elimnar dato\n\t 4)Imprimir arbol "
                + "(BFS)\n\t 5)Notacion Prefija (preorden)\n\t 6)Notacion Infija"
                + " (inorden)\n\t 7)Notacion Postfija (postorden)\n\t 8)Salr\n\t Opcion: ");
            op=in.nextInt();
            switch(op){
                case 1:
                    System.out.print("Ingresa la raiz: ");
                    root = new Nodo(in.nextInt());
                    System.out.println();
                    break;
                case 2:
                    Nodo n,p=null;
                    int hijo=0;
                    if(root!=null){
                        System.out.print("Quien va a ser el nodo padre: ");
                        p=search(root,in.nextInt());
                        while(p==null){
                            System.out.print("\nIngrese un nuevo nodo padre: ");
                            p=search(root,in.nextInt());
                        }
                        System.out.print("Que hijo va a ser?\n  1)Izquierdo\n  "
                                        + "2)Derecho\n  Opcion: ");
                        hijo=in.nextInt();
                        System.out.print("Agregar: ");
                        n=new Nodo(in.nextInt());
                        add(p,n,hijo-1);
                    }else{
                        System.out.println("Primero debes crear un arbol");
                    }
                    System.out.println();
                    break;
                case 3:
                    Nodo b;
                    if(root!=null){
                        System.out.print("Eliminar: ");
                        int nodo=in.nextInt();
                        b = search(root,nodo);
                        if(b!=null && b.valor==nodo)
                            remove(b);
                        else
                            System.out.println("El nodo "+nodo+" no existe en el arbol");
                    }else{
                        System.out.println("Primero debes crear un arbol");
                    }
                    System.out.println();
                    break;
                case 4:
                    System.out.print("El arbol es: ");
                    breadthFrist();
                    System.out.println("\n");
                    break;
                case 5:
                    if(root!=null){
                        System.out.print("La notacion prefija del arbol es: ");
                        PreOrden(root);
                        System.out.println("\n");
                    }else{
                        System.out.println("Primero debes crear un arbol");
                        System.out.println();
                    }
                    break;
                case 6:
                    if(root!=null){
                        System.out.print("La notacion infija del arbol es: ");
                        InOrden(root);
                        System.out.println("\n");
                    }else{
                        System.out.println("Primero debes crear un arbol");
                        System.out.println();
                    }
                    break;
                case 7:
                    if(root!=null){
                        System.out.print("La notacion postfija del arbol es: ");
                        PostOrden(root);
                        System.out.println("\n");
                    }else{
                        System.out.println("Primero debes crear un arbol");
                        System.out.println();
                    }
                    break;
                case 8:
                    System.out.println("Regresando al menu principal...\n");
                    break;
                default:
                    System.out.println("Opcion invalida\n");
                    break;
            }
        }while(op!=8);
    }
}
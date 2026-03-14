/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package practica6alcantaraalfredo;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.ArrayList;

/**
 *
 * @author Spide
 */
public class GraphDirPond {
    int V;
    LinkedList<Integer> adjArray[];
    //LinkedList<arista> adjArray[];
    
    GraphDirPond(int v){
        V=v;
        adjArray = new LinkedList[V];
        for(int i=0; i<v; i++)
           adjArray[i] = new LinkedList();
    }
    
    void addEdge(int v, int w,int valor){
        adjArray[v].add(w);
        adjArray[v].add(valor);
        /*arista a = new arista(w,valor);
        adjArray[v].add(a);
        */
    }
    
    void printGraph(GraphDirPond graph){
        for(int v=0; v<graph.V; v++){
            System.out.println("Lista de Adyacencia del vertice "+ v);
            System.out.println(v);
            for(int i = 0; i < graph.adjArray[v].size();i+=2){
                System.out.println(" -> "+graph.adjArray[v].get(i)+" /Valor del vertice: "+graph.adjArray[v].get(i+1));
            }
            System.out.println("\n");
        }
    }
    
    void Primm(int s){
        PriorityQueue<Integer> PQ = new PriorityQueue();
        //LinkedList<Integer> queue = new LinkedList<>();
        boolean visited[] = new boolean[V];
        
        for(int i = 0; i < adjArray[s].size();i+=2){
            //PQ.add(adjArray[s].get(i+1));
            //PQ = new PriorityQueue(adjArray[s].get(i+1));
            PQ.add(adjArray[s].get(i));
            /*if(i!=0){
                for(int j = i; j>=2 ;j-=2){
                    if(adjArray[s].get(i+1) < adjArray[s].get(j-1)){
                        queue.add(0,adjArray[s].get(i+1));
                        System.out.print(adjArray[s].get(i+1));
                        System.out.print(" "+adjArray[s].get(j-1)+"\n");
                    }else if(j == 2){
                        queue.add(adjArray[s].get(i+1));
                        System.out.print(adjArray[s].get(i+1));
                        System.out.print(" "+adjArray[s].get(j-1)+"\n");
                    }
                }
            }else{
                queue.add(adjArray[s].get(i+1));
            }*/
            
        }
        
        //PriorityQueue<ArrayList> PQ2 = new PriorityQueue();
        /*LinkedList<ArrayList> queue2 = new LinkedList<>();
        for(int i = 0; i < adjArray[s].size();i+=2){
            ArrayList array = new ArrayList();
            array.add(adjArray[s].get(i));
            array.add(adjArray[s].get(i+1));
            if(!queue2.isEmpty()){
                
            }else{
                queue2.add(array);
                //PQ2.add(array);
            }
        }
        //System.out.println(PQ2);
        System.out.println(queue2);*/
        
        visited[s] = true;
        
        /*while(!PQ.isEmpty()){
            //guardar la primer arita de PQ y avanzar hacia el nodo
            //arista = PQ.poll();
            
            //Comparar si el nodo fue visitado
            if(!visited[nodo]){
                //System.out.println(arista);
                //for(int i = 0; i < adjArray[s].size();i+=2){
                    PQ.add(adjArray[s].get(i+1));
                visited[nodo] = true;
            }
        }*/
        System.out.println(PQ);
    }   
}

class arista{
    int valor;
    int des;
    
    arista(int w,int valor){
        this.valor = valor;
        this.des = w;
    }
}
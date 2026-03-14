/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package practica6alcantaraalfredo;

import java.util.Iterator;
import java.util.LinkedList;

/**
 *
 * @author Spide
 */
public class Graph {
    int V;
    LinkedList<Integer> adjArray[];
    
    Graph(int v){
        V=v;
        adjArray = new LinkedList[V];
        for(int i=0; i<v; i++)
           adjArray[i] = new LinkedList();
    }
    
    void addEdge(int v, int w){
        adjArray[v].add(w);
        /*Para cambiar de grafo no dirigido a dirigido
        se debe borrar o comentar la linea adjArray[w].add(v)*/
        adjArray[w].add(v);
    }
    
    void printGraph(Graph graph){
        for(int v=0; v<graph.V; v++){
            System.out.println("Lista de Adyacencia del vertice "+ v);
            System.out.print(v);
            for(Integer node : graph.adjArray[v]){
                System.out.print(" -> "+node);
            }
            System.out.println("\n");
        }
    }
    
    void BFS(int s){
        boolean visited[] = new boolean[V];
        
        LinkedList<Integer> queue = new LinkedList<Integer>();
        
        visited[s]=true;
        queue.add(s);
        
        while(queue.size() != 0){
            s = queue.poll();
            System.out.print(s+" ");
            
            Iterator<Integer> i = adjArray[s].listIterator();
            while(i.hasNext()){
                int n = i.next();
                if(!visited[n]){
                    visited[n] = true;
                    queue.add(n);
                }
            }
        }
    }
    
    void DFSutil(int v, boolean visited[]){
        visited[v] = true;
        System.out.print(v+" ");
        
        Iterator<Integer> i = adjArray[v].listIterator();
        while(i.hasNext()){
            int n =i.next();
            if(!visited[n]){
                DFSutil(n,visited);
            }
        }
    }
    
    void DFS(int v){
        boolean visited[] = new boolean[V];
        DFSutil(v,visited);
    }
}
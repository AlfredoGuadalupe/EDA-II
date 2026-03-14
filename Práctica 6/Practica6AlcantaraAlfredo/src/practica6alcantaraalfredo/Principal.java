/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package practica6alcantaraalfredo;

import java.util.Scanner;
/**
 *
 * @author Spide
 */
public class Principal {
    Scanner sc = new Scanner(System.in);

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        /*int V=5;//tamaño del grafo
        Graph graph = new Graph(V);
        graph.addEdge(0, 1);
        graph.addEdge(0, 4);
        graph.addEdge(1, 2);
        graph.addEdge(1, 3);
        graph.addEdge(1, 4);
        graph.addEdge(2, 3);
        graph.addEdge(3, 4);
        graph.printGraph(graph);*/
        
        //Ejercicio 2 inciso c. 
        /*int a=-1;
        System.out.print("Ingresa el numero de nodos del grafo: ");
        int tam = sc.nextInt();
        Graph graph2 = new Graph(tam);
        
        do{
            System.out.println("Que quieres hacer.\n 1)Ingresar una arista.\n 2)Mostrar el grafo.\n 3)Salir.");
            a = sc.nextInt();
            switch(a){
                case 1:
                    int v,w;
                    int ref = tam-1;
                    System.out.println("Los nodos deben ser desde 0 hasta "+ref);
                    System.out.print("Nodo origen: ");
                    v=sc.nextInt();
                    System.out.print("Nodo destino:");
                    w=sc.nextInt();
                    graph2.addEdge(v, w);
                    break;
                case 2:
                    graph2.printGraph(graph2);
                    break;
                case 3:
                    System.out.println("Hasta pronto");
                    break;
                default: System.out.println("Opcion invalida"); break;
            }
        }while(a!=3);*/
        
        //Ejercicio 3
        /*int b=-1;
        System.out.print("Ingresa el numero de nodos del grafo: ");
        int tam2 = sc.nextInt();
        GraphDirPond graph3 = new GraphDirPond(tam2);
        
        do{
            System.out.println("Que quieres hacer.\n 1)Ingresar una arista.\n 2)Mostrar el grafo.\n 3)Salir.");
            b = sc.nextInt();
            switch(b){
                case 1:
                    int v,w,pond;
                    int ref = tam2-1;
                    System.out.println("Los nodos deben ser desde 0 hasta "+ref);
                    System.out.print("Nodo origen: ");
                    v=sc.nextInt();
                    System.out.print("Nodo destino: ");
                    w=sc.nextInt();
                    System.out.print("Valor de la arista: ");
                    pond=sc.nextInt();
                    graph3.addEdge(v,w,pond);
                    break;
                case 2:
                    graph3.printGraph(graph3);
                    break;
                case 3:
                    System.out.println("Hasta pronto");
                    break;
                default: System.out.println("Opcion invalida"); break;
            }
        }while(b!=3);*/
        
        //Ejercicio 4
        /*int V4=5;//tamaño del grafo
        Graph graph4 = new Graph(V4);
        //Grafo dirigido
        graph4.addEdge(0, 1);
        graph4.addEdge(1, 4);
        graph4.addEdge(2, 1);
        graph4.addEdge(2, 3);
        graph4.addEdge(3, 4);
        graph4.addEdge(4, 0);
        graph4.addEdge(4, 2);
        System.out.print("BFS iniciando en 3: ");
        graph4.BFS(3);
        System.out.println();
        System.out.print("BFS iniciando en 2: ");
        graph4.BFS(2);
        System.out.println();
        System.out.print("BFS iniciando en 4: ");
        graph4.BFS(4);
        System.out.println();
        
        int V4_2=5;//tamaño del grafo
        Graph graph4_2 = new Graph(V4_2);
        //Grafo dirigido
        graph4_2.addEdge(0, 1);
        graph4_2.addEdge(1, 4);
        graph4_2.addEdge(2, 4);
        graph4_2.addEdge(3, 2);
        graph4_2.addEdge(4, 0);
        graph4_2.addEdge(4, 3);
        System.out.print("BFS iniciando en 0: ");
        graph4_2.BFS(0);
        System.out.println();
        System.out.print("BFS iniciando en 4: ");
        graph4_2.BFS(4);
        System.out.println();
        System.out.print("BFS iniciando en 1: ");
        graph4_2.BFS(1);
        System.out.println();*/
        
        /*Hasta este ejercicio se han estado usando grafos dirigidos
         pero para el siguiente se deberá cambiar a grafos
         no dirigidos quitando el comentario de la linea 30 de la 
         clase Graph*/
        //Ejercicio 5
        /*int V5=8;//tamaño del grafo
        Graph graph5 = new Graph(V5);
        graph5.addEdge(0, 2);
        graph5.addEdge(0, 4);
        graph5.addEdge(0, 6);
        graph5.addEdge(1, 5);
        graph5.addEdge(3, 7);
        graph5.addEdge(4, 5);
        graph5.addEdge(4, 7);
        graph5.addEdge(5, 7);
        System.out.print("DFS iniciando en 0: ");
        graph5.DFS(0);
        System.out.println();
        System.out.print("DFS iniciando en 5: ");
        graph5.DFS(5);
        System.out.println();
        System.out.print("DFS iniciando en 7: ");
        graph5.DFS(7);
        System.out.println();
        
        int V5_1=5;//tamaño del grafo
        Graph graph5_1 = new Graph(V5_1);
        graph5_1.addEdge(0, 1);
        graph5_1.addEdge(1, 4);
        graph5_1.addEdge(2, 4);
        graph5_1.addEdge(3, 2);
        graph5_1.addEdge(4, 0);
        graph5_1.addEdge(4, 3);
        System.out.print("\nGrafo de prueba 1: ");
        System.out.print("\nDFS iniciando en 1: ");
        graph5_1.DFS(1);
        System.out.println();
        
        
        int V5_2=6;//tamaño del grafo
        Graph graph5_2 = new Graph(V5_2);
        graph5_2.addEdge(0, 1);
        graph5_2.addEdge(1, 3);
        graph5_2.addEdge(2, 1);
        graph5_2.addEdge(2, 3);
        graph5_2.addEdge(3, 4);
        graph5_2.addEdge(4, 2);
        graph5_2.addEdge(5, 0);
        System.out.print("\nGrafo de prueba 2: ");
        System.out.print("\nDFS iniciando en 5: ");
        graph5_2.DFS(5);
        System.out.println();
        
        int V5_3=7;//tamaño del grafo
        Graph graph5_3 = new Graph(V5_3);
        graph5_3.addEdge(0, 2);
        graph5_3.addEdge(1, 2);
        graph5_3.addEdge(1, 5);
        graph5_3.addEdge(2, 6);
        graph5_3.addEdge(3, 1);
        graph5_3.addEdge(4, 2);
        graph5_3.addEdge(5, 3);
        graph5_3.addEdge(6, 4);        
        System.out.print("\nGrafo de prueba 3: ");
        System.out.print("\nDFS iniciando en 2: ");
        graph5_3.DFS(2);
        System.out.println();*/
        
        GraphDirPond graph6 = new GraphDirPond(5);
        graph6.addEdge(0, 1, 2);
        graph6.addEdge(0, 4, 5);
        graph6.addEdge(0, 2, 3);
        graph6.addEdge(0, 3, 1);
        /*graph6.addEdge(1, 2, 4);
        graph6.addEdge(1, 3, 7);
        graph6.addEdge(1, 4, 9);
        graph6.addEdge(2, 3, 7);
        graph6.addEdge(3, 4, 2);*/
        graph6.Primm(0);
    }
}

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mezcla;

import java.io.*;
import java.util.List;
import java.util.LinkedList;
import java.util.Scanner;
import java.util.ArrayList;

/**
 * @author Alcantara Guerrero Alfredo Guadalupe
 * Clase mezclaEA, esta clase contiene los metodos necesarios para realizar el ordenamiento
 * ascendente por mezcla equilibrada de una lista de enteros.
 */
public class mezclaE{
  /**
   * Este metodo es donde se hace el ordenamiento principalmente, recibe una lista de enteros
   * separa la informacion en bloques ordenados, los reparte entre 2 archivos auxiliares (F1.txt Y F2.txt),
   * luego mezcla los bloques correspondientes dentro de un tercer archivo auxiliar (F0.txt) procurando que el bloque resultante
   * este ordenado de manera ascendente, lee el archivo terminado y comprueba si ya termino de ordenarlo. Si dentro del tercer
   * archivo hay solo un bloque ordenado ascendentemente termina la ejecucion pero si existe un minimo de 2 bloques
   * reparte los bloques en los entre F1 y F2, los mezcla en orden ascendente, guarda la mezcla en F0.txt y repite la comprobacion
   * para saber si ya termino o repite el proceso. la ejecucion termina hasta que quede solo un bloque del mismo tamaño que
   * el de la lista que recibio como parametro.
   *
   * @param l0 Una lista de enteros
   */
  static void sort(List<Integer> l0){
    List<Integer> lista0 = new LinkedList<>();
    lista0.addAll(l0);
    int tam = lista0.size(),n=1;
    List<ArrayList<Integer>> l1 = new ArrayList<>();
    List<ArrayList<Integer>> l2 = new ArrayList<>();
    List<ArrayList<Integer>> lf = new ArrayList<>();
    StringBuilder str = new StringBuilder();
    StringBuilder str2 = new StringBuilder();
    StringBuilder str0 = new StringBuilder();

    File me = new File("Mezcla equilibrada");
    me.mkdir();
    Archivos.crear("Mezcla equilibrada\\F1.txt");
    Archivos.crear("Mezcla equilibrada\\F2.txt");
    Archivos.crear("Mezcla equilibrada\\F0.txt");
    str0.append("Archivo original:\n");
    for(int i =0;i<tam;i++){
      if(i!=0){
        str0.append(",");
      }
      str0.append(lista0.get(i));
    }

    System.out.println("Iteracion "+n+":");
    generarClaves(lista0,l1,l2,str,str2);

    int b = MezclarClaves(l1,l2,lf,str0,n);
    n++;
    System.out.println();
    while(b != tam){
      System.out.println("Iteracion "+n+":");
      repartirClaves("Mezcla equilibrada\\F0.txt",lf,l1,l2,str,str2,n);
      b = MezclarClaves(l1,l2,lf,str0,n);
      System.out.println();
      n++;
    }
    str.insert(0,"Iteracion 1:\n");
    str2.insert(0,"Iteracion 1:\n");
    Archivos.escribir("Mezcla equilibrada\\F1.txt", str);
    Archivos.escribir("Mezcla equilibrada\\F2.txt", str2);
    Archivos.escribir("Mezcla equilibrada\\F0.txt", str0);
    System.out.print("El archivo ordenado es: ");
    for(int i = 0 ; i<tam; i++){
      if(i!=0){
        System.out.print(",");
      }
      System.out.print(lf.get(0).get(i));
    }
    System.out.println("\n");
    System.out.println("El resultado fue guardado en F0.txt dentro de la carpeta Mezcla equilibrada\n");
  }

  /**
   * Este metodo solo se usa una vez al inicio de mezclaEA, es el que reparte la lista resultante de la lectura del archivo
   * en bloques ordenados ascendentemente y los reparte entre F1.txt. y F2.txt. Para hacer esto comprueba los datos que ya esten ordenados
   * y los separa conviertiendolos en bloques.
   * @param l0 Una lista de enteros
   * @param l1 Una lista de arreglos dinamicos de enteros
   * @param l2 Una lista de arreglos dinamicos de enteros
   * @param str Un constructor de cadenas
   * @param str Un constructor de cadenas
   */
  static void generarClaves(List<Integer> l0,List<ArrayList<Integer>> l1,List<ArrayList<Integer>> l2,StringBuilder str,StringBuilder str2){
    int n=0;

    while(!l0.isEmpty()){
      ArrayList<Integer> datos1 = new ArrayList<>();
      ArrayList<Integer> datos2 = new ArrayList<>();
      if(n%2 == 0){
        if(n != 0)
          str.append(",");
        while(l0.size() != 1 && l0.get(0) <= l0.get(1)){
          str.append(Integer.toString(l0.get(0)));
          datos1.add(l0.get(0));
          l0.remove(0);
          str.append(",");
        }
        if(!l0.isEmpty()){
          str.append(Integer.toString(l0.get(0)));
          datos1.add(l0.get(0));
          l0.remove(0);
            n++;
        }
        l1.add(datos1);
      }else if(n%2 == 1){
        if(n != 1)
          str2.append(",");
        while(l0.size() != 1 && l0.get(0) <= l0.get(1)){
          str2.append(Integer.toString(l0.get(0)));
          datos2.add(l0.get(0));
          l0.remove(0);
          str2.append(",");
        }
        if(!l0.isEmpty()){
          str2.append(Integer.toString(l0.get(0)));
          datos2.add(l0.get(0));
          l0.remove(0);
          n++;
        }
        l2.add(datos2);
      }
    }
    System.out.println("F1:{"+str+"}");
    System.out.println("F2:{"+str2+"}");
  }

  /**
   * Este metodo lee los archivos auxiliares F1 y F2, mezcla los bloques correspondientes y los guarda en F0.txt. La mezcla se inicia con
   * el primer bloque en F1 y el primer bloque de F2, se busca al número menor de entre los dos bloques a mezclar, se guarda dentro de F0,
   * luego se busca al siguiente mas pequeño y se guarda nuevamente en F0; este proceso se repite hasta que ya no existan mas numeros en
   * ambos bloques y se pasa a los siguienes bloques repitiendo el mismo metodo de mezcla hasta que ya no haya mas bloques por mezclar.
   * Si existe un bloque que no se pueda meclar con otro se guarda en F0 tal y como está. El método devuelve un entero que representa el tamaño
   * del bloque mas grande que resulta despues de la mezcla de todos los bloques de F1 y F2.
   *
   * @param l1 Una lista de arreglos dinamicos de enteros
   * @param l2 Una lista de arreglos dinamicos de enteros
   * @param lf Una lista de arreglos dinamicos de enteros
   * @param str0 Un constructor de cadenas
   * @param cont Un entero
   * @return b Un entero
   */
  static int MezclarClaves(List<ArrayList<Integer>> l1,List<ArrayList<Integer>> l2,List<ArrayList<Integer>> lf,StringBuilder str0,int cont){
    ArrayList<Integer> datos = new ArrayList<>();
    StringBuilder mezcla = new StringBuilder();
    int b=0;

    while(!l1.isEmpty() && !l2.isEmpty()){
      if(!l2.get(0).isEmpty() && !l2.get(0).isEmpty()){
        if(l1.get(0).size()>0 && l1.get(0).get(0) <= l2.get(0).get(0)){
          mezcla.append(l1.get(0).get(0));
          datos.add(l1.get(0).get(0));
          if(l1.get(0).isEmpty() || !l2.get(0).isEmpty()){
                      mezcla.append(",");
          }
          l1.get(0).remove(0);
        }else{
          mezcla.append(l2.get(0).get(0));
          datos.add(l2.get(0).get(0));
          l2.get(0).remove(0);
          if(!l2.get(0).isEmpty() || !l1.get(0).isEmpty()){
            mezcla.append(",");
          }
        }
      }else if(!l1.get(0).isEmpty() && l2.get(0).isEmpty()){
        while(!l1.get(0).isEmpty()){
          mezcla.append(l1.get(0).get(0));
          datos.add(l1.get(0).get(0));
          l1.get(0).remove(0);
          if(!l1.get(0).isEmpty() || !l2.get(0).isEmpty()){
            mezcla.append(",");
          }
        }
      }else if(l1.get(0).isEmpty() && !l2.get(0).isEmpty()){
        while(!l2.get(0).isEmpty()){
          mezcla.append(l2.get(0).get(0));
          datos.add(l2.get(0).get(0));
          l2.get(0).remove(0);
          if(!l2.get(0).isEmpty() || !l1.get(0).isEmpty()){
            mezcla.append(",");
          }
        }
      }
      if(l1.get(0).isEmpty() && l2.get(0).isEmpty()){
        l1.remove(0);
        l2.remove(0);
        if(!l1.isEmpty() && !l2.isEmpty())
          mezcla.append(",");
        if(datos.size()>b){
          b=datos.size();
        }
        lf.add(datos);
        datos = new ArrayList<>();
      }
    }
    if(!l1.isEmpty()){
      mezcla.append(",");
      datos = new ArrayList<>();
      while(!l1.get(0).isEmpty()){
        mezcla.append(l1.get(0).get(0));
        datos.add(l1.get(0).get(0));
        l1.get(0).remove(0);
        if(!l1.get(0).isEmpty()){
          mezcla.append(",");
        }
      }
      l1.remove(0);
      lf.add(datos);
    }
    System.out.println("F0:{"+mezcla+"}");
    Archivos.escribir("Mezcla equilibrada\\F0.txt", mezcla);
    mezcla.insert(0,"\n\nIteracion "+cont+":\n");
    str0.append(mezcla.toString());
    l1.clear();
    l2.clear();
    return b;
  }

  /**
   * Este método lee el archivo F0.txt y reparte las claves guardadas entre F1 y F2 de manera alternando entre uno y otro. El primer bloque se guarda en
   * F1, el segundo en F2, el tercero en F1, y asi sucesivamente hasta que ya no haya más bloques que repartir.
   * @param s Una cadena de texto
   * @param lf Una lista de arreglos dinamicos de enteros
   * @param l1 Una lista de arreglos dinamicos de enteros
   * @param l2 Una lista de arreglos dinamicos de enteros
   * @param str Un constructor de cadenas
   * @param str2 Un constructor de cadenas
   * @param cont Un entero
   */
  static void repartirClaves(String s,List<ArrayList<Integer>> lf,List<ArrayList<Integer>> l1,List<ArrayList<Integer>> l2,StringBuilder str,StringBuilder str2,int cont){
    File file1 = new File(s);
    int n=0,c=0,c2=0,i;

    try {
      Scanner sc1 = new Scanner(file1);
      StringBuilder clave1=new StringBuilder();
      StringBuilder clave2=new StringBuilder();

      while(sc1.hasNextLine()){
        String linea=sc1.nextLine();
        String [] datos = linea.split(",");
        c2 += lf.get(0).size();
        ArrayList<Integer> datos1 = new ArrayList<>();
        ArrayList<Integer> datos2 = new ArrayList<>();
        while(!lf.isEmpty()){
          if(n%2==0 && n!=0)
            clave1.append(",");
          if(n%2==1 && n!=1) clave2.append(",");//hola
          for(i = c ; i < c2;i++){
            if(n%2==0){
              if(i!=0 && i > c)
                clave1.append(",");
                clave1.append(datos[i]);
                datos1.add(Integer.parseInt(datos[i]));
                Archivos.escribir("Mezcla equilibrada\\F1.txt",clave1);
            }else{
              if(i!=0 && i > c)
                clave2.append(",");
              clave2.append(datos[i]);
              datos2.add(Integer.parseInt(datos[i]));
              Archivos.escribir("Mezcla equilibrada\\F2.txt",clave2);
            }
          }
          if(n%2==0){
            l1.add(datos1);
            datos1 = new ArrayList<>();
          }else{
            l2.add(datos2);
            datos2 = new ArrayList<>();
          }
          lf.remove(0);
          if(!lf.isEmpty()){
            c=i;
            c2+=lf.get(0).size();
          }
          n++;
        }
      }
      System.out.println("F1:{"+clave1+"}");
      System.out.println("F2:{"+clave2+"}");
      clave1.insert(0,"\n\nIteracion "+cont+":\n");
      clave2.insert(0,"\n\nIteracion "+cont+":\n");
      str.append(clave1.toString());
      str2.append(clave2.toString());
    }catch (FileNotFoundException e){
      System.out.println("Error: " + e.getMessage());
      System.out.println();
    }catch(Exception e){
      System.out.println("Error: "+e.getMessage());
    }
  }
}
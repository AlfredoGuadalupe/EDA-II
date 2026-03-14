package archivos;


import java.io.*;
import java.util.Scanner;

public class Archivos{
      public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    FileReader fr;
    BufferedReader br;
    String archivo;
    int op;

      do{
        try {
          Scanner stdIn = new Scanner(System.in);
          System.out.print("Introduzca el nombre del archivo (con extension): ");
          fr = new FileReader(stdIn.nextLine());
          br = new BufferedReader(fr);
          System.out.println("Todo bien");
        }
        catch (FileNotFoundException e){
          System.out.println("No esta todo bien");
          //si no se encuentra el archivo se muestra estos mensajes
          System.out.println("Error: " + e.getMessage());
        }

        System.out.println("Elige una opcion:");
        System.out.println("1) Polifase. \n 2)Mezcla equilibrada. \n 3) RadixSort.\n 4) Salir");
        System.out.println("Opcion:");
        op = sc.nextInt();
        switch(op){
          case 1:
          polifase.sort(fr,br);
          //Ahorita creamos la clase polifase que recibe el archivo que estamos leyendo
            break;
          case 2:
          //mezclaE.sort(fr);
            break;
          case 3:
          //radixSort.sort(fr);
            break;
          case 4:
          System.out.println("Gracias por usar el proyecto.\n Hasta Luego");
            break;
          default:
            System.out.println("Opcion invalida.\n");
            break;
        }
      }while(op!=4);
    }
}

class polifase{
    static void sort(FileReader a, BufferedReader b){
    System.out.println("Debo hacer polifase");

    String linea;
    System.out.println();
    try{
    while((linea = b.readLine()) != null){
        String [] datos = linea.split(",");
        for (String dato : datos){
            System.out.print(dato+" ");
        }
    }
    System.out.println();
    }catch(Exception e){
        //
    }
    //Todo esto para verificar que todo esta bien.
    //Ahorita ser borra
  }
}

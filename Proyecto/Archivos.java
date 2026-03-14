import java.io.*;
import java.util.Scanner;
import java.util.List;
import java.util.LinkedList;

/**
 * @author Alcantara Guerrero Alfredo Guadalupe
 * En esta clase se compilan una serie de metodos para la lectura, escritura
 * y creación de archivos
 */
public class Archivos{
  /**
   * Este metodo es el que permite leer archivos, le solicita al usuario el nombre del archivo
   * (este archivo debe estar en la misma carpeta que contenga el .java y el .class de esta clase),
   * regresa una lista de enteros que incluyen todos los números dentro del archivo.
   * En caso de no encontar el archivo entra en un ciclo hasta que el usuario ingrese un archivo existente y que
   * se encuentre en la misma carpeta que el .java y el .class de Archivos
   */
  static List<Integer> Leer() {
    FileReader fr;
    BufferedReader br;
    List<Integer> numeros = new LinkedList<>();
    String continuar = "";

    do{
      try {
        Scanner stdIn = new Scanner(System.in);
        System.out.print("Introduzca el nombre del archivo (con extension): ");
        fr = new FileReader(stdIn.nextLine());
        br = new BufferedReader(fr);

        String linea;
        int i=0;
        System.out.println();
        while((linea = br.readLine()) != null){
          String [] datos = linea.split(","); //Leemos los datos que ya sabemos, estan separados por comas y los agregamos a un arreglo
          for(String dato: datos)
            numeros.add(Integer.parseInt(dato)); //Agregamos los datos obtenidos a una lista convirtiendolos en enteros
        }
        continuar = "";
      }catch (FileNotFoundException e){
        System.out.println("Error: " + e.getMessage());
        System.out.println();
        continuar = "s";
      } catch (Exception e) {
        System.out.println("Error: " + e.getMessage());
        System.out.println();
        continuar = "s";
      }
    }while(continuar.equals("s") || continuar.equals("S")); //Continua meramente si es que el archivo si fue revisado, sino, detiene la ejecución
    return numeros;
  }
  /**
   * Este método se encarga de crear un archivo, recibe una cadena de texto que corresponde al nombre
   * del archivo a crear. Si recibe como arguento solo el nombre del archivo lo crea en la misma carpeta
   * en la que se encuentre el .java y .class de Archivos. Si la cadena especifica una carpeta dentro de esta
   * entonces el archivo se crea ahi mismo.
   *
   * @param s Cadena de texto
   * @return numeros Una lista de enteros
   */
  static void crear(String s){
    File F = new File(s);
    if(!F.exists()){
      try {
        F.createNewFile();
      }catch (IOException e) {
        System.out.println("IO: " + e.getMessage());
      }
    }
  }
  /**
   * Este metodo recibe como parametro una cadena de texto que representa el nombre
   * de un archivo y un constructor de cadenas que representa la informacion,
   * abre el archivo y le escribe lo que esté en el constructor de cadenas.
   *
   * @param s Cadena de texto
   * @param str Constructor de cadenas de texto
   */
  static void escribir(String s, StringBuilder str){
    PrintWriter fileOut;
    try{
      fileOut = new PrintWriter(s);
      fileOut.print(str);
      fileOut.close();
    }catch (IOException e) {
      System.out.println("IO: " + e.getMessage());
    }
  }
}
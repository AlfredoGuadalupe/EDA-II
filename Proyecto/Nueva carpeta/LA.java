import java.io.*;
import java.util.Scanner;
import java.util.List;
import java.util.LinkedList;

public class LA {
    public static void main(String[] args) {
        /*File F0 = new File("F0.txt");
        if(!F0.exists()){
            try {
                F0.createNewFile();
                System.out.println("El archivo " + F0.getName() + " ha sido creado");
            } catch (Exception e) {
                System.err.println("Ya existe el archivo");
            }
        }*/

        FileReader fr;
        BufferedReader br;
        
        try {
            Scanner stdIn = new Scanner(System.in);
            System.out.print("Introduzca el nombre del archivo (con extensión): ");


            fr = new FileReader(stdIn.nextLine());
            br = new BufferedReader(fr);

            List<Integer> a = new LinkedList<>();
            //String [] datos = new String[30];

            String linea;
            int i=0;
            System.out.println();
            while((linea = br.readLine()) != null){
                String [] datos = linea.split(",");
                for(String dato: datos)
                    a.add(Integer.parseInt(dato));
            }
            System.out.println(a);
        }catch (FileNotFoundException e){
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            //TODO: handle exception
        }

    }
}
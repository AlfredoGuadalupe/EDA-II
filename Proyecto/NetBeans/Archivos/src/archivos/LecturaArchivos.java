/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package archivos;

import java.io.*;
import java.util.Scanner;
import java.util.LinkedList;
import java.util.List;

public class LecturaArchivos {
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
        List<Integer> a = new LinkedList<>();
        a.size();
        try {
            Scanner stdIn = new Scanner(System.in);
            System.out.print("Introduzca el nombre del archivo (con extensión): ");


            fr = new FileReader(stdIn.nextLine());
            br = new BufferedReader(fr);

            String linea;
            System.out.println();
            while((linea = br.readLine()) != null){
                String [] datos = linea.spl;
                for (int i=0 ; i < datos.length;i++){
                    a[i] = Integer.parseInt(datos[i]);
                }
            }
            for(int var:a){
                System.out.println(var+" ");
            }
            System.out.println();
        }catch (FileNotFoundException e){
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            //TODO: handle exception
        }

    }
}

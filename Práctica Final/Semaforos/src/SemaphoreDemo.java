/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Edgar
 */
import java.util.concurrent.*; 


  
//A shared resource/class. 
//una clase/recurso compartidos
class Shared  
{ 
    static int count = 0; 
} 
  
class MyThread extends Thread 
{ 
    Semaphore sem; 
    String threadName; 
    public MyThread(Semaphore sem, String threadName)  
    { 
        super(threadName); 
        this.sem = sem; 
        this.threadName = threadName; 
    } 
  
    @Override
    public void run() { 
          
        // run by thread A (run para el hilo A)
        if(this.getName().equals("A")) 
        { 
            System.out.println("Starting " + threadName); 
            try 
            { 
                // First, get a permit. primero espera por un permiso
                System.out.println(threadName + " is waiting for a permit."); 
              
                // acquiring the lock (adquiere un candado)
                sem.acquire(); 
              
                System.out.println(threadName + " gets a permit."); //ya tiene permiso
          
                // Now, accessing the shared resource. 
                // other waiting threads will wait, until this  
                // thread release the lock 
                
                //accede al recurso compartido los otros hilos esperan hasta que este hilo abra su candado
                for(int i=0; i < 5; i++) 
                { 
                    Shared.count++; 
                    System.out.println(threadName + ": " + Shared.count); 
          
                    // Now, allowing a context switch -- if possible. 
                    // for thread B to execute 
                    Thread.sleep(10); //duerme por 10 milisegundos
                } 
            } catch (InterruptedException exc) { 
                    System.out.println(exc); 
                } 
          
                // Release the permit. //libera el permiso
                System.out.println(threadName + " releases the permit."); 
                sem.release(); 
        } 
          
        // run by thread B run para el hilo B
        else
        { 
            System.out.println("Starting " + threadName); 
            try 
            { 
                // First, get a permit. /Primero obtiene un permiso
                System.out.println(threadName + " is waiting for a permit."); 
              
                // acquiring the lock 
                sem.acquire(); 
              
                System.out.println(threadName + " gets a permit."); 
          
                // Now, accessing the shared resource. 
                // other waiting threads will wait, until this  
                // thread release the lock 
                for(int i=0; i < 5; i++) 
                { 
                    Shared.count--; 
                    System.out.println(threadName + ": " + Shared.count); 
          
                    // Now, allowing a context switch -- if possible. 
                    // for thread A to execute 
                    Thread.sleep(10); 
                } 
            } catch (InterruptedException exc) { 
                    System.out.println(exc); 
                } 
                // Release the permit. 
                System.out.println(threadName + " releases the permit."); 
                sem.release(); 
        } 
    } 
} 
  
// Driver class 
public class SemaphoreDemo  
{ 
    public static void main(String args[]) throws InterruptedException  
    { 
        // creating a Semaphore object 
        // with number of permits 1 
        Semaphore sem = new Semaphore(1); 
          
        // creating two threads with name A and B 
        // Note that thread A will increment the count 
        // and thread B will decrement the count
        MyThread mt1 = new MyThread(sem, "A"); 
        MyThread mt2 = new MyThread(sem, "B"); 
          
        // stating threads A and B iniciando los hilos
        mt1.start(); 
        mt2.start(); 
          
        // waiting for threads A and B  esperando a que los hilos terminen su ejecución
        mt1.join(); 
        mt2.join(); 
          
        // count will always remain 0 after 
        // both threads will complete their execution //el contador siempre va a terminar con el valor 0
        System.out.println("count: " + Shared.count); 
    } 
} 


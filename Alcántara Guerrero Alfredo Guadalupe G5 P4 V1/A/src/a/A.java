/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package a;

/**
 *
 * @author Spide
 */
public class A{
	public static void main(String[] args) {
            
                Motor m = new Motor();
		Auto elRayo = new Auto();
		Mecanico juan = new Mecanico();

                elRayo.setM(m, 1, 0);
		elRayo.setDescompuesto(m);
		juan.arreglarAuto(elRayo,m);
		elRayo.arrancar();
	}
}
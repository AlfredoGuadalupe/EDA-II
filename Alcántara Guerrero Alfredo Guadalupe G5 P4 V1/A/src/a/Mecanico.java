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
public class Mecanico{
	private String numTarjeta;

	public void setNumTarjeta(String nt){
		numTarjeta = nt;
	}

	public String getNumTarjeta(){
		return numTarjeta;
	}

	public void arreglarAuto(Auto a, Motor m){
		if(!a.getDescompuesto()) System.out.println("Tu auto funciona correctamente");
		else{
                        a.setM(m, 1, 1);
                        a.setDescompuesto(m);
			System.out.println("He arreglado tu auto...");
		}
	}
}

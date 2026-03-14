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
public class Auto{
	private Motor m;
	private boolean descompuesto;
        
        public void setM(Motor a, int v, int b){
            a.setBujias(b);
            a.setValvulas(v);
            m = a;
        }
        
	public void setDescompuesto(Motor mt){
                if(mt.getValvulas() == 0 || mt.getBujias() == 0){
                    descompuesto = true;
                }
                else{
                    descompuesto = false;
                }
	}

	public boolean getDescompuesto(){
		return descompuesto;
	}
        
        public Motor getM(){
            return m;
        }

	public void arrancar(){
		if(descompuesto) System.out.println("No puedo arrancar....");
		else System.out.println("Arrancando, run, run, run");
	}
}

class Motor{
	private int valvulas;
	private int bujias;

	public void setValvulas(int v){
		valvulas = v;
	}

	public void setBujias(int b){
		bujias = b;
	}

	public int getValvulas(){
		return valvulas;
	}

	public int getBujias(){
		return bujias;
	}
}
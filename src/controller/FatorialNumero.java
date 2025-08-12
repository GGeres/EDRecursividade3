package controller;

public class FatorialNumero {
	
	public FatorialNumero() {
		super();
	}
	
	public int fatNum(int num) {
		//Condição de Parada
		if(num == 1) {
			return num;
		} else {
			return num * fatNum(num - 1);
		}
	}
	
	
}

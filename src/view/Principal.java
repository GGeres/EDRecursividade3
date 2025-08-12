package view;

import controller.FatorialNumero;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FatorialNumero fn = new FatorialNumero();
		
		int x = 8;
		int fatNumero = fn.fatNum(x);
		System.out.println(fatNumero);		
	}

}

package es.uned.common;

import java.util.Scanner;

public class GUI {
	
	private static final Scanner teclado = new Scanner(System.in);
	
	public static int menu(String mensaje, String[] opciones) {
		
		System.out.println(mensaje);
		for (int opcionIndice = 0; opcionIndice < opciones.length; opcionIndice++) {
			System.out.println((opcionIndice + 1) + ".- " + opciones[opcionIndice]);
		}
		int option = teclado.nextInt();
		teclado.nextLine();
		return option;
	}
	
	public static String input(String titulo, String mensaje) {
		System.out.println(titulo);
		System.out.println(mensaje);
		return teclado.nextLine();
	}
}

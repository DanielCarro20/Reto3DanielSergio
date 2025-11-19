package Reto3;

import java.util.Scanner;

public class funciones1 {
	public static String capitalizarString(String nombre) {
		if (nombre.length() > 0) {
			String nombreFormateado = Character.toUpperCase(nombre.charAt(0)) + nombre.substring(1).toLowerCase();
			return nombreFormateado;
		}
		return nombre;
	}
			
	public static String longitudMenor(String[] nombres) {
		String menor = "";
		for (int i = 0; i < nombres.length; i++) {
			String nombre = nombres[i];
			if (menor.equals("") || nombre.length() < menor.length()) {
				menor = nombre;
			}
		}
		return menor;
	}
	
	public static String primerNombre(String[] nombres) {
		String primero = nombres[0];
		for (int i = 1; i < nombres.length; i++) {
			String nombre = nombres[i];
			
			if (nombre.compareTo(primero) < 0) {
				primero = nombre;
			}
		}
		return primero;
			
		}
	
	public static String generarApodo(String nombre) {
		int longitud = nombre.length();
		if (longitud < 4) {
			return nombre + longitud;
		}
		String primerasTres = nombre.substring(0, 3);
		char ultima = nombre.charAt(longitud - 1);

		return primerasTres + ultima + longitud;
	}

	public static void menu1(Scanner sc) {
		
		String palabra = "";

		do {
			System.out.println("Introduce un nombre hasta que haya una cadena vacía: ");
			palabra = sc.nextLine();
			char primeraletra = palabra.charAt(0);
			String resto = palabra.substring(1);
			palabra = primeraletra + resto;

		} while (palabra.equals(""));

	}

}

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

	public static String longitudMenor(String nombre) {
		int menor = 0;
		if (nombre.length() < menor.length()) {
			menor = nombre;
		}

	}

	public static int primerNombre(String nombre) {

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

	public static void menu1(Scanner Sc) {
		Scanner sc = new Scanner(System.in);

		do {
			System.out.println("Introduce un nombre hasta que haya una cadena vacía: ");
			String palabra = sc.nextLine();

		} while (palabra == " ");

	}

}

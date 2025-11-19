package Reto3;

import java.util.Scanner;

public class funciones2 {
	
	
	public static int contarPalabras(String frase, Scanner sc) {
		int contador = 1;
		
		for (int i = 0; i < frase.length(); i++) {
			char c = frase.charAt(i);
		
			if (c == ' ') {
				contador++;
			}
			
		
		}
		return contador;
	}
	
	
	public static String invertirFrase(String frase, Scanner sc) {
		frase = frase + " ";
		String palabra = "";
		String inversa = "";
		
		for (int i = 0; i < frase.length(); i++) {
			char c = frase.charAt(i);
			
			if (c !=' ') {
				palabra = palabra + c;
			}
			else {
				if (!palabra.isEmpty()) {
					inversa = palabra + " " + inversa;
				}
				palabra ="";
			}
		
			
			
		}
		return inversa.trim();
	}
	
	
	public static String palabraLarga(String frase, Scanner sc) {
		frase = frase + " ";
		
		String palabra = "";
		String mayor = "";
		
		for (int i = 0; i < frase.length(); i++) {
			char c = frase.charAt(i);
			
			if (c != ' ') {
				palabra = palabra + c; }
				else {
					if (!palabra.isEmpty() && palabra.length() > mayor.length()){
						mayor = palabra;
					}
					palabra = "";
				}
			}
			
		
		return mayor;
	}

}

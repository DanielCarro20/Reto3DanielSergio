package Reto3;

import java.util.Scanner;

public class reto3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println(funciones1.capitalizarString("pola"));
		System.out.println(funciones1.generarApodo("Esmeralda"));

		
		System.out.println(funciones2.contarPalabras("Hola Pola Caliente", sc));
		System.out.println(funciones2.invertirFrase("Hola estamos en Zaragoza", sc));
		System.out.println(funciones2.palabraLarga("Hola somos los Zaragozanos", sc));
	}

}

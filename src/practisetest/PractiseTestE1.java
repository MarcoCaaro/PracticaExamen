package practisetest;

import java.util.Scanner;

public class PractiseTestE1 {
public static void main(String[] args) {
	/*Escribe un programa que le pida al usuario 3 números enteros y calcule la media. 
	 *  La media debe imprimirse con decimales. */
	//Declaramos las variable tipo entero
	int n1;
	int n2;
	int n3;
	//Declaramos la variable double, que nos servirá para el calculo de la media
	double media;
	//Iniciamos el Scanner
	Scanner sc = new Scanner (System.in);
	//Pedimos que imprima los 3 numeros
	System.out.println("Introduce 3 numeros enteros: ");
	//Leemos y guardamos en el scanner los 3 numeros
	n1 = sc.nextInt();
	n2 = sc.nextInt();
	n3 = sc.nextInt();
	//damos valor a la media
	media = (n1 + n2 + n3) / 3;
	//Imprimimos el resultado de la media
	System.out.println("La media de tus numeros es: " + media);
	sc.close();
	
	
	
	
}
}

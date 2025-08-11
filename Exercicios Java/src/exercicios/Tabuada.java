package exercicios;

import java.util.Scanner;

public class Tabuada {

	public static void main(String[] args) {
		// Variável
		int tabuada;
		
		// Objeto
		Scanner teclado = new Scanner(System.in);
		
		// Entrada
		System.out.println("Tabuada");
		System.out.print("Digite o número da tabuada desejada: ");
		tabuada = teclado.nextInt();
		
		// Processamento e Saída
		System.out.println("-----------------------------------");
		for (int valor = 1; valor <= 10; valor++) {
			System.out.println(tabuada + " x " + valor + " = " + (tabuada * valor));
		}
		
		teclado.close();
	}

}

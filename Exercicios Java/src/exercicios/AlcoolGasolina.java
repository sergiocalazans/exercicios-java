package exercicios;

import java.util.Scanner;

public class AlcoolGasolina {

	public static void main(String[] args) {
		/*
		Para carros com motor flex é preciso ter cautela ao escolher o 		combustível na hora de abastecer. A principal diferença de preços e 		vantagens entre os dois combustíveis está na proporção preço X 		desempenho. 	Para o álcool ser mais vantajoso do que a gasolina, o 		preço do litro tem que 	custar até 70% do litro da gasolina. Baseado 		nestas informações desenvolva 	um aplicativo no console (terminal) para 		determinar qual é o combustível 	mais vantajoso para abastecer.
		 */

		// Variáveis
		double alcool, gasolina;
		
		// Objeto
		Scanner teclado = new Scanner(System.in);
		
		// Entrada
		System.out.println("Álcool x Gasolina");
		
		System.out.print("Digite o valor do álcool: ");
		alcool = teclado.nextDouble();
		
		System.out.print("Digite o valor da gasolina: ");
		gasolina = teclado.nextDouble();
		
		// Processamento e Saída
		teclado.close();
		if (alcool < (0.7 * gasolina)) {
			System.out.println("Abastecer com Álcool.");
		} else {
			System.out.println("Abastecer com Gasolina.");
		}
		
	}

}

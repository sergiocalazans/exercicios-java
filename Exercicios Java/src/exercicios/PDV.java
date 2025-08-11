package exercicios;

import java.text.DecimalFormat;
import java.util.Scanner;

public class PDV {

	public static void main(String[] args) {
		/* 
		 Descrição: Exercício 3 - Desenvolva uma aplicação 
		 no console (terminal) de ponto de vendas (PDV), 
		 conforme modelo abaixo:

		- Valor total: 200,00
		- Desconto(%): 5
		- Total com desconto: 190,00 (valor calculado)
		- Valor pago: 200,00
		- Troco: 10,00 (valor calculado)
		 */
		
		// Variáveis
		double total, desconto, totalDesconto, valorPago, troco;
		
		// Objetos
		Scanner teclado = new Scanner(System.in);
		DecimalFormat formatador = new DecimalFormat("#0.00");
		
		// Entrada 1
		System.out.println("Ponto de Vendas (PDV)");
		System.out.print("Valor total: ");
		total = teclado.nextDouble();
		System.out.print("Desconto (%): ");
		desconto = teclado.nextDouble();
		
		// Processamento 1
		totalDesconto = total - (desconto * total) / 100;
		
		// Saída 1
		System.out.println("Total com desconto: R$ " + formatador.format(totalDesconto));
		
		// Entrada 2
		System.out.println("_____________________________");
		System.out.print("Valor pago em dinheiro: ");
		valorPago = teclado.nextDouble();
		
		// Processamento 2
		troco = valorPago - totalDesconto;
		
		// Saída 2
		System.out.println("Troco: R$ " + formatador.format(troco));
		teclado.close();

	}

}

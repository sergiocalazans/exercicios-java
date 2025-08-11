package exercicios;

import java.text.DecimalFormat;
import java.util.Scanner;

public class IMC {

	public static void main(String[] args) {

		// Variáveis
		double peso, altura, imc;

		// Objetos
		Scanner teclado = new Scanner(System.in);
		DecimalFormat formatador = new DecimalFormat("#0.00");

		// Entrada
		System.out.println("Cálculo IMC");
		System.out.print("Digite o seu peso (kg): ");
		peso = teclado.nextDouble();
		System.out.print("Digite a sua altura (m): ");
		altura = teclado.nextDouble();

		// Processamento
		imc = peso / (altura * altura);

		// Saída
		System.out.println("\nIMC: " + formatador.format(imc));

		// Classificação do IMC
		if (imc < 18.5) {
			System.out.println("Classificação: Abaixo do peso");
		} else if (imc < 25.0) {
			System.out.println("Classificação: Peso normal");
		} else if (imc < 30.0) {
			System.out.println("Classificação: Sobrepeso");
		} else if (imc < 35.0) {
			System.out.println("Classificação: Obesidade Grau I");
		} else if (imc < 40.0) {
			System.out.println("Classificação: Obesidade Grau II");
		} else {
			System.out.println("Classificação: Obesidade Grau III (mórbida)");
		}

		teclado.close();
	}
}


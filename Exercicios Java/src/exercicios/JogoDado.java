package exercicios;

import java.util.Scanner;

public class JogoDado {

	public static void main(String[] args) {
		// Variável
		char opcao = 's';
		
		// Objetos
        Scanner teclado = new Scanner(System.in);
        
        // Processamento
        System.out.println("Jogo do Dado");
        while (opcao == 's') {
        	System.out.println("\nLançamento do DADO...................");
        	int dado = (int) (Math.random() * 6 + 1);
        	System.out.println("Face do dado: " + dado);
        	System.out.print("Deseja lançar o dado novamente (s/n) ? ");
        	opcao = teclado.next().charAt(0);
        }
        
        System.out.println("\nJogo encerrado!");
        teclado.close();
	}

}

package exercicios;

import java.util.Random;
import java.util.Scanner;

public class JoKenPo {

    public static void main(String[] args) {

        // Variáveis
        int jogador, computador;
        int pontosJogador = 0, pontosComputador = 0;
        int rodada = 1;
        String[] opcoes = { "Pedra", "Papel", "Tesoura" };

        // Objetos
        Scanner teclado = new Scanner(System.in);
        Random aleatorio = new Random();

        System.out.println("________JoKenPô________");
        System.out.println("Melhor de 3 rodadas!\n");

        while (pontosJogador < 2 && pontosComputador < 2) {
        	System.out.println("----"+ rodada + "ª Rodada----");
            System.out.println("1. Pedra");
            System.out.println("2. Papel");
            System.out.println("3. Tesoura");
            System.out.print("\nDigite a opção desejada (1-3): ");
            
            jogador = teclado.nextInt();

            if (jogador < 1 || jogador > 3) {
                System.out.println("Opção inválida! Tente novamente.\n");
                continue;
            }

            computador = aleatorio.nextInt(3) + 1; // 1 a 3

            System.out.println("\nJogador escolheu: " + opcoes[jogador - 1]);
            System.out.println("Computador escolheu: " + opcoes[computador - 1]);

            if (jogador == computador) {
                System.out.println("Resultado: Empate!\n");
            } else if (
                (jogador == 1 && computador == 3) ||
                (jogador == 2 && computador == 1) ||
                (jogador == 3 && computador == 2)
            ) {
                System.out.println("Resultado: Jogador venceu esta rodada!\n");
                pontosJogador++;
            } else {
                System.out.println("Resultado: Computador venceu esta rodada!\n");
                pontosComputador++;
            }

            System.out.println("Placar parcial → Jogador: " + pontosJogador + " | Computador: " + pontosComputador + "\n");
            rodada += 1;
        }

        // Resultado final
        if (pontosJogador == 2) {
            System.out.println("🎉 JOGADOR VENCEU O JOGO!");
        } else {
            System.out.println("💻 COMPUTADOR VENCEU O JOGO!");
        }

        teclado.close();
    }
}

import java.util.Scanner;
import java.util.Random;

public class Adivinha {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Random rd = new Random();

        int numerosecreto = rd.nextInt(50) + 1;
        int palpites = 0;
        int tentativas = 0;

        System.out.println("=== JOGO DE ADIVINHAÇÃO ===");
        System.out.println("Pensei em um número entre 1 e 50. Tente adivinhar!");

        while (palpites != numerosecreto){
            System.out.println("Digite seu palpite");
            palpites = sc.nextInt();
            tentativas++;

            if (palpites < numerosecreto) {
                System.out.println("O número é MAIOR que " + palpites);
            } else if (palpites > numerosecreto) {
                System.out.println("O número é MENOR que " + palpites);
            } else {
                System.out.println("\n🎉 PARABÉNS! Você acertou!");
                System.out.println("O número era " + numerosecreto);
                System.out.println("Você precisou de " + tentativas + " tentativas.");
            }
        }
        sc.close();
    }
}

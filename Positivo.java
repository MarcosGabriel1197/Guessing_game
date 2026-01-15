import java.util.Scanner;

public class Positivo {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite números e para parar, digite um número negativo");
        int n = sc.nextInt();
        int contador = 0;

        while (n >= 0){
            System.out.println(n);
            contador += n;
            n = sc.nextInt();
        }

        System.out.println("O valor da soma é " + contador);
        sc.close();
    }
}

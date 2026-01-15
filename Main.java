import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um intervalo de número");
        int n = sc.nextInt();
        int contador = 0;

        while(contador <= n){
            System.out.println(contador);
            contador += 2;
        }
        sc.close();
    }
}

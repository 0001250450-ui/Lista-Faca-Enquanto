package Lista_Faça_Enquanto;
import java.util.Scanner;

public class exercicio18 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int maiores50 = 0, menores20 = 0;

        System.out.println("Digite 10 números:");
        for (int i = 0; i < 10; i++) {
            int n = leitor.nextInt();
            if (n > 50) maiores50++;
            if (n < 20) menores20++;
        }
        System.out.println("Maiores que 50: " + maiores50);
        System.out.println("Menores que 20: " + menores20);
        leitor.close();
    }
}

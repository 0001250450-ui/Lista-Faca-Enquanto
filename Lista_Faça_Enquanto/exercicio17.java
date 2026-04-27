package Lista_Faça_Enquanto;
import java.util.Scanner;

public class exercicio17 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int n, somaPares = 0;

        System.out.println("Digite números (0 para sair):");
        n = leitor.nextInt();

        while (n != 0) {
            if (n % 2 == 0) somaPares += n;
            n = leitor.nextInt();
        }
        System.out.println("Soma apenas dos pares: " + somaPares);
        leitor.close();
    }
}

package Lista_Faça_Enquanto;
import java.util.Scanner;

public class exercicio16 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int n, contador = 0;

        System.out.println("Digite números (0 para sair):");
        n = leitor.nextInt();

        while (n != 0) {
            if (n >= 10 && n <= 50) contador++;
            n = leitor.nextInt();
        }
        System.out.println("Números entre 10 e 50: " + contador);
        leitor.close();
    }
}
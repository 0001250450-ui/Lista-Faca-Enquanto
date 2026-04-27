package Lista_Faça_Enquanto;
import java.util.Scanner;

public class exercicio11 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite o valor inicial: ");
        double valor = leitor.nextDouble();
        int repeticoes = 0;

        while (valor <= 1000) {
            valor *= 1.05; // Aumento de 5%
            repeticoes++;
        }
        System.out.printf("Valor final: %.2f%n", valor);
        System.out.println("Repetições: " + repeticoes);
        leitor.close();
    }
}
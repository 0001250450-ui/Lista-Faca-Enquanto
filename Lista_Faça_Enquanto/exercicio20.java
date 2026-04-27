package Lista_Faça_Enquanto;
import java.util.Scanner;

public class exercicio20 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        double preco, total = 0;

        System.out.println("Digite os preços (0 para finalizar):");
        preco = leitor.nextDouble();

        while (preco != 0) {
            total += preco;
            preco = leitor.nextDouble();
        }

        System.out.println("Total: " + total);
        if (total > 500) {
            total *= 0.90;
            System.out.println("Desconto de 10% aplicado!");
        }
        System.out.println("Valor final: " + total);
        leitor.close();
    }
}
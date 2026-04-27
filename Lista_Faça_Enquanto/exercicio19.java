package Lista_Faça_Enquanto;
import java.util.Scanner;

public class exercicio19 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int n, qtd = 0;
        double soma = 0;

        System.out.println("Digite números (0 para sair):");
        n = leitor.nextInt();

        while (n != 0) {
            if (n > 100) {
                soma += n;
                qtd++;
            }
            n = leitor.nextInt();
        }

        if (qtd > 0) System.out.println("Média dos números > 100: " + (soma / qtd));
        else System.out.println("Nenhum número maior que 100 foi digitado.");
        leitor.close();
    }
}
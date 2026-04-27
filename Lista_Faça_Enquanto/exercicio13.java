package Lista_Faça_Enquanto;
import java.util.Scanner;

public class exercicio13 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int numero, qtd = 0;
        double soma = 0;

        System.out.println("Digite números (0 para sair):");
        numero = leitor.nextInt();

        while (numero != 0) {
            soma += numero;
            qtd++;
            numero = leitor.nextInt();
        }

        if (qtd > 0) {
            System.out.println("Quantidade: " + qtd);
            System.out.println("Soma total: " + soma);
            System.out.println("Média: " + (soma / qtd));
        }
        leitor.close();
    }
}
package Lista_Faça_Enquanto;
import java.util.Scanner;

public class exercicio3 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int soma = 0;
        int numero = -1;

        System.out.println("Digite números para somar múltiplos de 3 (0 para parar):");
        while (numero != 0) {
            numero = leitor.nextInt();
            if (numero != 0 && numero % 3 == 0) {
                soma += numero;
            }
        }
        System.out.println("A soma dos múltiplos de 3 é: " + soma);
        leitor.close();
    }
}
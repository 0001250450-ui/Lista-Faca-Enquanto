package Lista_Faça_Enquanto;
import java.util.Scanner;

public class exercicio4 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        double soma = 0;
        int quantidade = 0;
        double numero = 0;

        System.out.println("Digite números (negativo para parar):");
        while (true) {
            numero = leitor.nextDouble();
            if (numero < 0) break;
            soma += numero;
            quantidade++;
        }

        if (quantidade > 0) {
            System.out.println("Média dos números positivos: " + (soma / quantidade));
        } else {
            System.out.println("Nenhum número positivo foi digitado.");
        }
        leitor.close();
    }
}
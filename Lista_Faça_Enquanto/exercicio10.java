package Lista_Faça_Enquanto;
import java.util.Scanner;

public class exercicio10 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int numero, somaPar = 0, somaImpar = 0;

        System.out.println("Digite números (0 para sair):");
        numero = leitor.nextInt();

        while (numero != 0) {
            if (numero % 2 == 0) somaPar += numero;
            else somaImpar += numero;
            numero = leitor.nextInt();
        }
        System.out.println("Soma dos pares: " + somaPar);
        System.out.println("Soma dos ímpares: " + somaImpar);
        leitor.close();
    }
}
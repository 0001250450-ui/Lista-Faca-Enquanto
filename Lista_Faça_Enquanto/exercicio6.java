package Lista_Faça_Enquanto;
import java.util.Scanner;

public class exercicio6 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int numero;
        int maior = Integer.MIN_VALUE;
        int menor = Integer.MAX_VALUE;

        System.out.println("Digite números (0 para parar):");
        while (true) {
            numero = leitor.nextInt();
            if (numero == 0) break;

            if (numero > maior) maior = numero;
            if (numero < menor) menor = numero;
        }

        System.out.println("Maior valor: " + maior);
        System.out.println("Menor valor: " + menor);
        leitor.close();
    }
}


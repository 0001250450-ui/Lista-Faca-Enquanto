package Lista_Faça_Enquanto;
import java.util.Scanner;

public class exercicio8 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int numero = -1;
        int contador = 0;

        System.out.println("Digite números (0 para parar):");
        while (numero != 0) {
            numero = leitor.nextInt();
            if (numero != 0 && numero % 5 == 0) {
                contador++;
            }
        }
        System.out.println("Quantidade de múltiplos de 5 digitados: " + contador);
        leitor.close();
    }
}
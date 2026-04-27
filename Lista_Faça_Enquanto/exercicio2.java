package Lista_Faça_Enquanto;
import java.util.Scanner;

public class exercicio2 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int contador = 0;
        int numero = -1; // Iniciamos com um valor diferente de 0

        System.out.println("Digite números (digite 0 para parar):");
        while (numero != 0) {
            numero = leitor.nextInt();
            if (numero > 10) {
                contador++;
            }
        }
        System.out.println("Quantidade de números maiores que 10: " + contador);
        leitor.close();
    }
}
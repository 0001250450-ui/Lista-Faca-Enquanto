package Lista_Faça_Enquanto;
import java.util.Scanner;

public class exercicio5 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int numero = -1;

        while (numero != 0) {
            System.out.print("Digite um número (0 para parar): ");
            numero = leitor.nextInt();
            if (numero != 0) {
                System.out.println("O dobro de " + numero + " é " + (numero * 2));
            }
        }
        leitor.close();
    }
}

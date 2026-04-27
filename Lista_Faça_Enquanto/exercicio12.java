package Lista_Faça_Enquanto;
import java.util.Scanner;

public class exercicio12 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite um número maior que 1: ");
        double num = leitor.nextDouble();
        int divisoes = 0;

        while (num > 1) {
            num /= 2;
            divisoes++;
        }
        System.out.println("Divisões realizadas: " + divisoes);
        leitor.close();
    }
}

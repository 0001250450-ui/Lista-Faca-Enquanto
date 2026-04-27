package Lista_Faça_Enquanto;
import java.util.Scanner;

public class exercicio7 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int soma = 0;
        int contador = 1;

        while (contador <= 8) {
            System.out.print("Digite o " + contador + "º número: ");
            int num = leitor.nextInt();
            if (num > 50) {
                soma += num;
            }
            contador++;
        }
        System.out.println("Soma dos valores maiores que 50: " + soma);
        leitor.close();
    }
}
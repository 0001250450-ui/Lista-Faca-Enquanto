package Lista_Faça_Enquanto;
import java.util.Scanner;

public class exercicio1 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Informe o valor limite: ");
        int limite = leitor.nextInt();
        int soma = 0;

        while (soma <= limite) {
            System.out.print("Digite um número para somar: ");
            soma += leitor.nextInt();
        }

        System.out.println("A soma total ultrapassou o limite! Soma final: " + soma);
        leitor.close();
    }
}
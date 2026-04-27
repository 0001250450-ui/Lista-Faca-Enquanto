package Lista_Faça_Enquanto;
import java.util.Scanner;

public class exercicio14 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        double nota;

        System.out.print("Digite uma nota (0 a 10): ");
        nota = leitor.nextDouble();

        while (nota < 0 || nota > 10) {
            System.out.print("Nota inválida! Digite novamente: ");
            nota = leitor.nextDouble();
        }
        System.out.println("Nota válida registrada: " + nota);
        leitor.close();
    }
}
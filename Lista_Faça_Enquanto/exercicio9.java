package Lista_Faça_Enquanto;
import java.util.Scanner;

public class exercicio9 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int numero, contador = 0;

        System.out.println("Digite números (0 para sair):");
        numero = leitor.nextInt();

        while (numero != 0) {
            if (numero >= 20 && numero <= 80) {
                contador++;
            }
            numero = leitor.nextInt();
        }
        System.out.println("Valores entre 20 e 80: " + contador);
        leitor.close();
    }
}

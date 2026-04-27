package Lista_Faça_Enquanto;
import java.util.Scanner;

public class exercicio15 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int senha;

        System.out.print("Digite a senha: ");
        senha = leitor.nextInt();

        while (senha != 1234) {
            System.out.print("Senha incorreta! Tente novamente: ");
            senha = leitor.nextInt();
        }
        System.out.println("Acesso Permitido");
        leitor.close();
    }
}
import java.util.Scanner;

public class CampoMinadoJava {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char[][] campo = new char[4][4];
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                campo[i][j] = '-';
            }
        }
        campo[1][2] = '*';

        while (true) {

            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    System.out.print(campo[i][j] + " ");
                }
                System.out.println();
            }

            System.out.print("Escolha a linha (0-3): ");
            int linha = sc.nextInt();

            System.out.print("Escolha a coluna (0-3): ");
            int coluna = sc.nextInt();


            if (linha < 0 || linha >= 4 || coluna < 0 || coluna >= 4) {
                System.out.println("Posição inválida! Escolha valores entre 0 e 3.");
                continue;
            }

            if (campo[linha][coluna] == '*') {
                System.out.println("0BOOM! Você perdeu!");
                break;
            } else {
                System.out.println("Posição segura!");
                campo[linha][coluna] = 'O';
            }
        }

    }
}




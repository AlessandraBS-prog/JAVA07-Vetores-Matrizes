import java.util.Scanner;

public class DiagonaisMatriz {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);
        int[][] matriz = new int[3][3];
        int somaPrincipal = 0, somaSecundaria = 0;

        System.out.println("Digite os elementos da matriz 3x3:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("Elemento [" + i + "][" + j + "]: ");
                matriz[i][j] = leia.nextInt();
            }
        }

        System.out.print("\nDiagonal Principal: ");
        for (int i = 0; i < 3; i++) {
            System.out.print(matriz[i][i] + " ");
            somaPrincipal += matriz[i][i];
        }

        System.out.print("\nDiagonal Secundária: ");
        for (int i = 0; i < 3; i++) {
            System.out.print(matriz[i][2 - i] + " ");
            somaSecundaria += matriz[i][2 - i];
        }

        System.out.println("\n\nSoma da Diagonal Principal: " + somaPrincipal);
        System.out.println("Soma da Diagonal Secundária: " + somaSecundaria);

        leia.close();
    }
}

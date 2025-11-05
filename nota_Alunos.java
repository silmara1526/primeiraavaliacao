package avaliacoesmentoriatech;
import java.util.Scanner;
class SistemaEscolar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite as 8 notas anuais do aluno:");
        double[] notas = new double[8];
        for (int i = 0; i < 8; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = scanner.nextDouble();
        }

        double[] mediasBimestrais = new double[4];
        for (int i = 0; i < 4; i++) {
            mediasBimestrais[i] = (notas[i * 2] + notas[i * 2 + 1]) / 2;
        }

        double[] mediasSemestrais = new double[2];
        mediasSemestrais[0] = (mediasBimestrais[0] + mediasBimestrais[1]) / 2;
        mediasSemestrais[1] = (mediasBimestrais[2] + mediasBimestrais[3]) / 2;

        double mediaFinal = (mediasSemestrais[0] + mediasSemestrais[1]) / 2;

        System.out.println("\nResultados:");
        System.out.println("Médias Bimestrais:");
        for (int i = 0; i < 4; i++) {
            System.out.println("Bimestre " + (i + 1) + ": " + String.format("%.2f", mediasBimestrais[i]);
        }
        System.out.println("\nMédias Semestrais:");
        for (int i = 0; i < 2; i++) {
           System.out.println("Semestre " + (i + 1) + ": " + String.format("%.2f", mediasSemestrais[i]);
        }
        System.out.println("\nMédia Final: " + String.format("%.2f", mediaFinal);
    }
}

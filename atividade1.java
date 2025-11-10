import java.util.Scanner;

public class atividade1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double[] notas = new double[8];

        // Entrada das 8 notas
        System.out.println("=== SISTEMA DE NOTAS ESCOLAR ===");
        for (int i = 0; i < 8; i++) {
            System.out.print("Digite a " + (i + 1) + "ª nota: ");
            notas[i] = input.nextDouble();
        }

        // Cálculo das médias bimestrais (cada bimestre tem 2 notas)
        double[] mediasBimestrais = new double[4];
        int index = 0;
        for (int i = 0; i < 8; i += 2) {
            mediasBimestrais[index] = (notas[i] + notas[i + 1]) / 2.0;
            index++;
        }

        // Cálculo das médias semestrais (cada semestre tem 2 bimestres)
        double[] mediasSemestrais = new double[2];
        mediasSemestrais[0] = (mediasBimestrais[0] + mediasBimestrais[1]) / 2.0;
        mediasSemestrais[1] = (mediasBimestrais[2] + mediasBimestrais[3]) / 2.0;

        // Cálculo da média final (média das médias semestrais)
        double mediaFinal = (mediasSemestrais[0] + mediasSemestrais[1]) / 2.0;

        // Exibição dos resultados
        System.out.println("\n=== RESULTADOS ===");
        for (int i = 0; i < 4; i++) {
            System.out.printf("Média do %dº bimestre: %.2f%n", i + 1, mediasBimestrais[i]);
        }

        for (int i = 0; i < 2; i++) {
            System.out.printf("Média do %dº semestre: %.2f%n", i + 1, mediasSemestrais[i]);
        }

        System.out.printf("MÉDIA FINAL DO ANO: %.2f%n", mediaFinal);

        input.close();
    }
}

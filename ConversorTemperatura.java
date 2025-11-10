import java.util.Scanner;

public class ConversorTemperatura {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("======================================");
        System.out.println("     CONVERSOR DE TEMPERATURAS");
        System.out.println("======================================");
        System.out.print("Informe a temperatura em Celsius (°C): ");

        double celsius = scanner.nextDouble();

        // Conversões
        double fahrenheit = (celsius * 9 / 5) + 32;
        double kelvin = celsius + 273.15;

        // Exibição dos resultados
        System.out.println("\n------------ RESULTADOS ------------");
        System.out.printf("Temperatura original: %.2f °C%n", celsius);
        System.out.printf("Convertida para Fahrenheit: %.2f °F%n", fahrenheit);
        System.out.printf("Convertida para Kelvin: %.2f K%n", kelvin);
        System.out.println("------------------------------------");

        scanner.close();
    }
}


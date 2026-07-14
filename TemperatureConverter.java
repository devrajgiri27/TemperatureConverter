import java.util.Scanner;

public class TemperatureConverter {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("=== Temperature Converter ===");
            System.out.println("1. Celsius to Fahrenheit");
            System.out.println("2. Fahrenheit to Celsius");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter temperature in Celsius: ");
                    double celsius = sc.nextDouble();
                    double fahrenheit = (celsius * 9 / 5) + 32;
                    System.out.println("Temperature in Fahrenheit: " + fahrenheit + " °F");
                }
                case 2 -> {
                    System.out.print("Enter temperature in Fahrenheit: ");
                    double fahrenheit = sc.nextDouble();
                    double celsius = (fahrenheit - 32) * 5 / 9;
                    System.out.println("Temperature in Celsius: " + celsius + " °C");
                }
                default -> System.out.println("Invalid Choice!");
            }
        }
    }
}
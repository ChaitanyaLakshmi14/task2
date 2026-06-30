import java.util.Scanner;

// Class for temperature conversion (OOP concept)
class TemperatureConverter {

    // Convert Celsius to Fahrenheit
    public double celsiusToFahrenheit(double c) {
        return (c * 9 / 5) + 32;
    }

    // Convert Fahrenheit to Celsius
    public double fahrenheitToCelsius(double f) {
        return (f - 32) * 5 / 9;
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        TemperatureConverter converter = new TemperatureConverter();

        System.out.println("Temperature Converter (OOP)");
        System.out.println("1. Celsius to Fahrenheit");
        System.out.println("2. Fahrenheit to Celsius");

        System.out.print("Choose option: ");
        int choice = sc.nextInt();

        if (choice == 1) {
            System.out.print("Enter Celsius: ");
            double c = sc.nextDouble();
            System.out.println("Fahrenheit: " + converter.celsiusToFahrenheit(c));
        } 
        else if (choice == 2) {
            System.out.print("Enter Fahrenheit: ");
            double f = sc.nextDouble();
            System.out.println("Celsius: " + converter.fahcrenheitToCelsius(f));
        } 
        else {
            System.out.println("Invalid choice!");
        }

        sc.close();
    }
}
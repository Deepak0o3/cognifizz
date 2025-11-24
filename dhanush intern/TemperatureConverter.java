import java.util.Scanner;

public class TemperatureConverter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the temperature value:");
        double temp = sc.nextDouble();

        System.out.println("Enter the unit (C for Celsius, F for Fahrenheit):");
        char unit = sc.next().toUpperCase().charAt(0);

        double converted;

        if (unit == 'C') {
            converted = (temp * 9/5) + 32;
            System.out.println("Temperature in Fahrenheit: " + converted);
        } 
        else if (unit == 'F') {
            converted = (temp - 32) * 5/9;
            System.out.println("Temperature in Celsius: " + converted);
        } 
        else {
            System.out.println("Invalid unit! Please enter C or F.");
        }

        sc.close();
    }
}
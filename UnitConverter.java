import java.util.Scanner;

public class UnitConverter {

    // --- Distance Conversions ---
    public static double kmToMiles(double km) {
        return km * 0.621371;
    }

    public static double milesToKm(double miles) {
        return miles / 0.621371;
    }

    public static double metersToFeet(double meters) {
        return meters * 3.28084;
    }

    public static double feetToMeters(double feet) {
        return feet / 3.28084;
    }

    // --- Temperature Conversions ---
    public static double cToF(double c) {
        return (c * 9 / 5) + 32;
    }

    public static double fToC(double f) {
        return (f - 32) * 5 / 9;
    }

    // --- Weight Conversions ---
    public static double kgToPounds(double kg) {
        return kg * 2.20462;
    }

    public static double poundsToKg(double pounds) {
        return pounds / 2.20462;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        System.out.println(" Welcome to the Unit Converter CLI!");

        do {
            System.out.println("\nSelect Conversion Type:");
            System.out.println("1. Kilometers to Miles");
            System.out.println("2. Miles to Kilometers");
            System.out.println("3. Meters to Feet");
            System.out.println("4. Feet to Meters");
            System.out.println("5. Celsius to Fahrenheit");
            System.out.println("6. Fahrenheit to Celsius");
            System.out.println("7. Kilograms to Pounds");
            System.out.println("8. Pounds to Kilograms");
            System.out.println("0. Exit");

            System.out.print("\nEnter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter kilometers: ");
                    double km = sc.nextDouble();
                    System.out.printf("%.2f km = %.2f miles\n", km, kmToMiles(km));
                    break;

                case 2:
                    System.out.print("Enter miles: ");
                    double miles = sc.nextDouble();
                    System.out.printf("%.2f miles = %.2f km\n", miles, milesToKm(miles));
                    break;

                case 3:
                    System.out.print("Enter meters: ");
                    double meters = sc.nextDouble();
                    System.out.printf("%.2f m = %.2f ft\n", meters, metersToFeet(meters));
                    break;

                case 4:
                    System.out.print("Enter feet: ");
                    double feet = sc.nextDouble();
                    System.out.printf("%.2f ft = %.2f m\n", feet, feetToMeters(feet));
                    break;

                case 5:
                    System.out.print("Enter Celsius: ");
                    double c = sc.nextDouble();
                    System.out.printf("%.2f°C = %.2f°F\n", c, cToF(c));
                    break;

                case 6:
                    System.out.print("Enter Fahrenheit: ");
                    double f = sc.nextDouble();
                    System.out.printf("%.2f°F = %.2f°C\n", f, fToC(f));
                    break;

                case 7:
                    System.out.print("Enter kilograms: ");
                    double kg = sc.nextDouble();
                    System.out.printf("%.2f kg = %.2f lbs\n", kg, kgToPounds(kg));
                    break;

                case 8:
                    System.out.print("Enter pounds: ");
                    double pounds = sc.nextDouble();
                    System.out.printf("%.2f lbs = %.2f kg\n", pounds, poundsToKg(pounds));
                    break;

                case 0:
                    System.out.println(" Exiting... Thank you for using the converter!");
                    break;

                default:
                    System.out.println("Invalid choice! Please select between 0-8.");
            }

        } while (choice != 0);

        sc.close();
    }
}

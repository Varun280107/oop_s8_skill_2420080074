package skill1;
import java.util.Scanner;

public class software {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your age (byte): ");
        byte age = scanner.nextByte();
        System.out.print("Enter the current year (short): ");
        short currentYear = scanner.nextShort();
        System.out.print("Enter the population of your country (int): ");
        int population = scanner.nextInt();
        System.out.print("Enter the distance from Earth to the Moon in meters (long): ");
        long distanceToMoon = scanner.nextLong();
        System.out.print("Enter the value of Pi (float): ");
        float pi = scanner.nextFloat();
        System.out.print("Enter the acceleration due to gravity (double): ");
        double gravity = scanner.nextDouble();
        System.out.print("Enter your grade (char): ");
        char grade = scanner.next().charAt(0);
        System.out.print("Is Java fun to learn? (true/false): ");
        boolean isJavaFun = scanner.nextBoolean();
        System.out.println("\n--- Entered Data ---");
        System.out.println("Age (byte): " + age);
        System.out.println("Current Year (short): " + currentYear);
        System.out.println("Country Population (int): " + population);
        System.out.println("Distance to Moon (long): " + distanceToMoon + " meters");
        System.out.println("Value of Pi (float): " + pi);
        System.out.println("Gravity (double): " + gravity + " m/s²");
        System.out.println("Grade (char): " + grade);
        System.out.println("Is Java Fun? (boolean): " + isJavaFun);

        scanner.close();
    }
}

package skill1;

import java.util.Scanner;

public class student {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Roll Number (long): ");
        long rollNumber = scanner.nextLong();
        scanner.nextLine();
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Marks (float): ");
        float marks = scanner.nextFloat();
        System.out.print("Enter Gender (M/F) (char): ");
        char gender = scanner.next().charAt(0);
        System.out.print("Did the student pass? (true/false): ");
        boolean isPass = scanner.nextBoolean();
        System.out.println("\n=========== Student Summary Slip ===========");
        System.out.println("Roll Number : " + rollNumber);
        System.out.println("Name        : " + name);
        System.out.println("Gender      : " + gender);
        System.out.println("Marks       : " + marks + " / 1000");
        System.out.println("Result      : " + (isPass ? "Pass" : "Fail"));
        System.out.println("=============================================");

        scanner.close();
    }
}

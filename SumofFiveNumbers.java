//Input 5 numbers, calculate sum. Practice Scanner & arithmetic.

import java.util.InputMismatchException;
import java.util.Scanner;

public class SumofFiveNumbers {
    public static void main(String[] args) {
        int sum = 0;
        System.out.println("Enter any 5 numbers:");
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < 5; i++) {
            try {
                sum += sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter an integer.");
                i--;
                sc.nextLine(); // clear invalid input
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
                sc.nextLine();
                i--;

            }

        }
        System.out.println("Sum =" + sum);

    }
}

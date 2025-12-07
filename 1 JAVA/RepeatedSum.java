import java.util.Scanner;

public class RepeatedSum {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = input.nextInt(); // Read the number from the user

        // Repeat until the number becomes a single digit
        while (num >= 10) {
            int sum = 0;         // To store sum of digits for this round
            int temp = num;      // Temporary variable to show calculation

            System.out.print("Calculate sum of digits: ");

            // Extract digits one by one
            while (temp > 0) {
                int digit = temp % 10; // Get last digit
                sum += digit;          // Add it to sum

                // Print the digit with '+' if more digits are left
                if (temp / 10 > 0) {
                    System.out.print(digit + "+");
                } else {
                    System.out.print(digit);
                }

                temp /= 10; // Remove last digit
            }

            // Print the result of this round
            System.out.println("=" + sum);

            // Update num for the next iteration
            num = sum;
        }

        // When num is single-digit, print final result
        System.out.println("Final single digit: " + num);
    }
}



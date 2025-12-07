import java.util.Scanner;

public class ForLoop {
    public static void main(String[] args){

// We import Scanner so we can read input from the keyboard.

        Scanner input = new Scanner(System.in);  
        // Creates a Scanner object named 'sc' that reads numbers typed by the user.

        // We need to ask the user to enter 5 numbers.
        // So we use a for-loop that repeats 5 times.
        for (int i = 1; i <= 5; i++) {  
            // i starts at 1 and increases to 5.

            System.out.print("Enter number " + i + ": ");  
            // "Enter number " + i means:
            // join the text with the value of i → Enter number 1, Enter number 2, etc.

            int num = input.nextInt();  
            // Reads the number the user enters and stores it in variable 'num'.

            int sum = 0;  
            // This variable will store the sum of all digits in the number.

            // We use another variable 'n' so that we don't destroy the original 'num'.
            // This loop extracts digits one by one by dividing by 10 each time.
            for (int n = num; n > 0; n /= 10) {
                // n % 10 gives us the LAST digit of n.
                int digit = n % 10;

                // Add that last digit to our running sum.
                sum += digit;

                // n /= 10 removes the last digit.
                // Example: if n = 123 → after n/=10 → n = 12
            }

            // Print the final sum after extracting all digits.
            System.out.println("Sum of digits = " + sum);
        }
    }
}
    

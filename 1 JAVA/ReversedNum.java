import java.util.Scanner;
public class ReversedNum {
    public static void main(String[] args) {
        
Scanner input= new Scanner(System.in);
System.out.println("Enter a number :" );
int num= input.nextInt();

int reversed = 0;         // This will store the reversed number

        // Loop continues until num becomes 0
        while (num > 0) {

            // Extract the last digit
            int digit = num % 10;

            // Add the digit to reversed, shifting left by multiplying by 10
            reversed = reversed * 10 + digit;

            // Remove the last digit from num
            num /= 10;
        }

        // Print the reversed number
        System.out.println("Reversed number: " + reversed);
    

    }
}

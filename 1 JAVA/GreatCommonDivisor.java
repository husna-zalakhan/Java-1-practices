import java.util.Scanner;

public class GreatCommonDivisor {
    public static void main(String[] args) {

        Scanner input= new Scanner(System.in);

        System.out.println("Enter the first positive integer : ");
        int number1 = input.nextInt();

        
        System.out.println("Enter the second positive integer : ");
        int number2 = input.nextInt();

        if (number1 <= 0 || number2 <= 0) {
            
            input.close();
            return; 
        }
            int greatestCommonDivisor = 1; 

            int min = Math.min(number1, number2);

        for (int k = 1; k <= min; k++) {
            if (number1 % k == 0 && number2 % k == 0) {

                greatestCommonDivisor = k; 
            }
        }        
        System.out.println("The greatest common divisor of " + number1 + " and " + number2 + " is " + greatestCommonDivisor+".");
    }
}

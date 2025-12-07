  import java.util.Scanner;

public class ExamPractice2 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter the num: ");
        int num = input.nextInt();

        String status = (num >= 18) ? "Adult" : "Minor";

        System.out.println("Status: " + status);
    }
}


    


import java.util.Scanner;

public class ComplexGrade{
    public static void main(String[] args) {

        Scanner input= new Scanner(System.in);

        System.out.println("Enter marks1: ");
        int marks1= input.nextInt();

          System.out.println("Enter marks2: ");
        int marks2= input.nextInt();

          System.out.println("Enter marks3: ");
        int marks3= input.nextInt();

double average= (marks1+ marks2+ marks3)/3.0;

System.out.println("Average: "+ average);
       
if (marks1 < 40 || marks2 < 40 || marks3 < 40) {
            System.out.println("Grade: F");
        } else { 
             if (average >= 90) {
                System.out.println("Grade: A");
            } else if (average >= 80) {
                System.out.println("Grade: B");
            } else if (average >= 70) {
                System.out.println("Grade: C");
            } else if (average >= 60) {
                System.out.println("Grade: D");
            } else {
                System.out.println("Grade: F");

        }
        if (average< 0|| average >100) {
            System.out.println("Invalid Input ");
        }
    }
}

}



       

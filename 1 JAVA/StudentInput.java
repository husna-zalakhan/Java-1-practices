import java.util.Scanner;

public class StudentInput{
    public static void main(String[]args){

Scanner input= new Scanner(System.in);

//user's detail

System.out.print("Enter your name: ");
String name = input.nextLine();

System.out.print("Enter your age: ");
int age=input.nextInt();

System.out.print("Enter your GPA: "); 
double gpa = input.nextDouble();

System.out.print("Are you enrolled? (true/false):");
boolean isEnrolled = input.nextBoolean();

//print out the details
System.out.println("\n--- Student Details ---");
System.out.println("Name: "+ name);
System.out.println("Age: "+age);
System.out.println("GPA: "+gpa);
System.out.println("Enrolled: " +isEnrolled);

age = age + 1;   // increase age by 1
gpa = gpa - 0.1; // decrease GPA by 0.1

//Print updated values
System.out.println("\n--- Updated Details--");
System.out.println("Updated Age: " + age);
System.out.println("Updated GPA: " + gpa);

//Close scanner
input.close();
}
}

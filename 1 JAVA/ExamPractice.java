import java.util.Scanner;
public class ExamPractice {
public static void main(String [] args){
    Scanner input = new Scanner (System.in);
   //Scanner method nextInt();
 int number1, number2, sum;
 System.out.println("Enter first integer: ");
 number1 = input.nextInt();

 System.out.println("Enter second integer: ");
 number2= input.nextInt();
 
 sum = number1+ number2;
 double average= (double) sum/2;
 System.out.printf("%s %d \n", "Sum is" , sum ); 
 System.out.printf("Average is %.2f\n", average);

 //System.out.println("The sum of "+ number1 +" " + "and "+ number2 +" " + "is " +sum + ".");
 //System.out.println("Average is " + average);

String name, profession; 
double height; 
char gender;

System.out.print("Enter your name:" );
name = input.next();
System.out.print("Enter our peofession:" );
profession= input.next();
System.out.print("Enter your height:" );
height= input.nextDouble();
System.out.print("Enter your gender: ");
gender = input.next().charAt(0);

System.out.printf("%s %s %n%s %s %n%s %.2f %n%s %s%n",
        "Name:", name,
        "Profession:", profession,
        "Height:", height,
        "Gender:", String.valueOf(gender));


System.out.println("Enter the fahrenheit temperature degree: ");
double faren = input.nextDouble();
double cel= (5.0/9)*(faren-32); 
System.out.println("Temperature is celsius " + cel );

input.close();

}    
}

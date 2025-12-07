  import java.util.Scanner;

public class ExamPractice2 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

       // System.out.print("Enter the num: ");
        //int num = input.nextInt();


        //String status = (num >= 18) ? "Adult"  : "Minor9"; 
        
        //? means “if the condition is true, choose this value.”
       //: means “otherwise, choose that value.”

        //System.out.println("Status: " + status);
     System.out.println("Enetr a day: "); 

        int day = input.nextInt();
     switch(day) { 
        case 1: System.out.println("you are intelligent");break;
        case 2: System.out.println("you are ugly"); break;
default: 
System.out.println("you are ok");
     }
    


    }
}


    


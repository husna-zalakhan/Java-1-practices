import java.util.Scanner;

public class DateValidator {
    public static void main(String[] args){

        Scanner input= new Scanner (System.in);

        System.out.print("Enter Day ");
        int day= input.nextInt();
        System.out.print("Enter Month ");
        int month= input.nextInt();
        System.out.print("Enter Year ");
        int year= input.nextInt();

        if (year> 0 && month >= 1 && month <= 12){

            if ((month==1 || month ==3 || month==5|| month==7 || month==8 || month==10 || month== 12 ) 
            && (day >=1 && day<= 31)){
                System.out.println("Valid Date");
            }
            else if((month ==4 || month ==6 || month== 9 || month == 11) && (day >= 1 && day<= 30)) {
                System.out.println("Valid Date");
            }
            else if (month== 2 && (day>= 1 && day <= 28)){
                System.out.println("Valid Date");
            }
            else {
                System.out.println("Invalid day for this month");
            }
        }

        //bonus challenge
        if (year<= 0){
            System.out.println("Invalid Year");
        }

        if (month <1 || month> 12) {
            System.out.println("Invalid month");
        }
    }    
}

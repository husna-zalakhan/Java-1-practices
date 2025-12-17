import java.util.Scanner;
public class IfStatement {
    public static void main(String[] args){
        Scanner input= new Scanner(System.in);

        System.out.print("Enter price: ");
        int price= input.nextInt();

        System.out.print("Enter age: ");
        int age= input.nextInt();

        System.out.print("Are you a member? (1 for Yes, 0 for No): ");
        int isMember= input.nextInt();  

        double discount=0;
        
        if (price>500 && isMember == 1 && (age < 18 || age > 60) ){
            discount =25;
        }
        else {
            if (price > 500) {
                discount += 10;
            }
            if (isMember == 1) {
                discount += 5;
            }
            if (age < 18 || age > 60) {
                discount += 5;
            }
        }
            
        double finalPrice = price - (price * discount / 100);

        // Output formatted like the example
        System.out.println("Total Discount: " + (int)discount + "%");
        System.out.println("Final Price: " + finalPrice);
        
    }

}

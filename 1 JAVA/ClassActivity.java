import java.util.Scanner;
public class ClassActivity {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        
        System.out.print("Entert the Temperature: ");

        double faren= input.nextDouble();
        double cels= (faren-32)*5/9;
        System.out.println("Temperature is Celsius: " + cels);

        
    }
}

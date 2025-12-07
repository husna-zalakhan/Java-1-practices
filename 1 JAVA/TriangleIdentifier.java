import java.util.Scanner;

public class TriangleIdentifier {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);

        System.out.print("Enter side a: ");
        int a= input.nextInt();
        System.out.print("Enter side b: ");
        int b= input.nextInt();
        System.out.print("Enter side c: ");
        int c= input.nextInt();

        if(a+b <=c || b+c <= a || a+c<= b){
            System.out.print("Not a valid triangle.");
        }
        if (a+b>c && b+c>a && a+c>b){
            if (a ==b && b==c) {
                System.out.print("Equilateral ");
            }

            if((a==b && b!=c)|| (a==c && b!=c) || (b==c && a!=b )){
                System.out.print("'Isosceles ");
            }

             if (a != b && b != c && a != c) {
                System.out.print("Scalene ");
            }


            if (a*a+b*b==c*c || b*b+c*c==a*a || a*a+c*c==b*b){
                System.out.print("Right-angled");
            }
            System.out.println();

        }

    }
}


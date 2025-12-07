public class ClassWork4 {

    // method that finds the minimum of two values
    public static void main(String[] args) {
     
    

        int a = 10;
        int b = 35;

        int min = findMin(a, b); // call the method

        System.out.println("The minimum value between " + a + " and " + b + " is " + min);
    
    }
public static int findMin(int x, int y){
    if (x < y )
        return x; 
    else 
        return y;
}
}

 
 
 


    

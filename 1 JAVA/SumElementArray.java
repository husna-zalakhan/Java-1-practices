public class SumElementArray {
    public static void main(String[] args) {
        
        int [] intArray = {5, 8, 12, 3, 7};

         int sum = 0;
         for (int i = 0; i < intArray.length; i++){
            sum = sum+ intArray[i];
         }

          System.out.print ("Sum = " + sum);
    }
}
    

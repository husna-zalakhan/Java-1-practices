public class MaximumElementArray {
    public static void main(String [] args){


        int [] intArray = {11, 25, 6, 42, 19};

        int max = intArray[0]; // we assume that the first element is max since we need a starting point to compare the rest of the elements with


        for( int i = 1 ; i < intArray.length; i++ ){
             if (intArray [i] > max) {
                max= intArray[i];
             
             }
            }
             System.out.print("Maximum Element: "+ max);             
    }
}

public class IntegerArray {
    public static void main(String [] args){
        //declare an array of five element 
      int [] intArray= new int[5] ;

      //store value for each array
      intArray[0] = 10; 
      intArray[1] = 20;
      intArray[2] = 30;
      intArray[3] = 40;
      intArray[4] = 50;

      //for loop: iterate every element i the array, it starts from 0 and will continue as long as i is less than the array size.
      for(int i= 0; i< intArray.length; i++) {
        System.out.print(intArray[i] + " ");
      }
    }
}

import java.util.Scanner;

public class ExistNumArray {
    public static void main(String[] args){

       Scanner input= new Scanner(System.in); 

       int [] intArray = {4, 9, 2, 7, 1, 8}; 

       System.out.print ("Enter a number: ");  
       int number = input. nextInt();

       boolean found= false; //we are starting with fakse since we did not searc the value yet. 

       for (int i = 0; i <intArray.length; i++) {
       if (intArray[i] == number) { //it compare the intArray element wit the number that user enter
       found = true; 
       break;
    }
    
  }
       if (found){
       System.out.println("Found");
      } else {
      System.out.println("Not Found");
}

    }
}

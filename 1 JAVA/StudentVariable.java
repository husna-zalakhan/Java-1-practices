public class StudentVariable { 
    public static void main(String[] args) {
        
        String name = "Husna";
        int age = 20;
        double gpa = 3.5;
        boolean isEnrolled = true; 

        age = age + 1;  // increment age by 1

        gpa= gpa-0.1;  //Decrease GPA by 0.1
         
        System.out.println("Student Name: "+ name);
        System.out.println("Student Age: " + (age-1));
        System.out.println("Student GPA: " + (gpa+0.1));
        System.out.println("Enrolled: " + isEnrolled);
        System.out.println("Updated Age: " + age);
        System.out.println("Updated GPA: " + gpa);
    }
}

 
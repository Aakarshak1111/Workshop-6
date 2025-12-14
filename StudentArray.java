import java.util.Scanner;

/**
 * Write a description of class StudentArray here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class StudentArray
{
   public static void main(String[] args){
       String[] students = {"Saroj", "Sushant", "Ujjwal", "Rabina", "Sandesh"};
       System.out.println("All student");
       
       for (int i = 0; i<students.length; i++){
           System.out.println(students[i]);
       }
       
       //this prints the array index 2 explicitly
       System.out.println("The name at index 2 is: " + students[2]);
       
       students[4] = "Hello";
       System.out.println("the changed name is: "+ students[4]);
       
       Scanner sc = new Scanner(System.in);
       System.out.println("\n Enter a new name to replace the index 1: ");
       String newName = sc.nextLine();
       students[1] = newName;
       
       System.out.println("The updated list is: ");
       for (int i = 0 ; i<students.length ; i++){
           System.out.println("The updated array list is: " + students[i]);
       }
       sc.close();
   }
}
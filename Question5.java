import java.util.Scanner;

/**
 * Write a description of class Question5 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Question5
{
    public static void main(String[] args){
        String[] districts = {"Morang", "Kathmandu", "Kaski", "Sindhuli"};
        
        System.out.println("Static District List:");
        for (int i = 0; i < districts.length; i++) {
            System.out.println((i + 1) + ". " + districts[i]);
        }
        
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        System.out.println("Enter the number of districts: ");
        
        sc.nextLine();
        
        String[] newDistrict = new String[n];
        
        System.out.println("Enter the name of the district: ");
        
        for (int i = 0 ; i < n; i++){
            System.out.println("District" + (i + 1) + ":");
            newDistrict[i] = sc.nextLine();
        }
        
        System.out.println("Printing th updated array: ");
        for(int i = 0; i < newDistrict.length; i++){
            System.out.println((i + 1) + "." + newDistrict[i]);
        }
        sc.close();
    }
}
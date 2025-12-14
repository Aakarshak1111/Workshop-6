import java.util.Scanner;

/**
 * Write a description of class Question4 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Question4
{
    public static void main(String[] args){
        int [] scores = {10, 20, 30, 40, 50};
        
        System.out.println("Static Scores:");
        
        for (int i = 0; i < scores.length; i++) {
            System.out.println(scores[i]);
        }
        
        int sum = 0;
        for(int score : scores){
            sum = sum + score;
        }
        System.out.println("Sum = " + sum);
        
        double avg = (double)sum/scores.length;
        System.out.println("The average is: " + avg);
        
        int highest = scores[0];
        int lowest = scores[0];
        
        for (int score : scores) {
            if (score > highest) highest = score;
            if (score < lowest) lowest = score;
        }

        System.out.println("Highest Score = " + highest);
        System.out.println("Lowest Score = " + lowest);
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the number of subjects: ");
        int n = sc.nextInt();
        
        int[] newScores = new int[n];
        System.out.println("Enter the scores");
        for (int i = 0; i < n; i++) {
            System.out.print("Score " + (i + 1) + ": ");
            newScores[i] = sc.nextInt();
        }
        
        System.out.println("Printing th updated array: ");
        for(int i = 0; i < newScores.length; i++){
            
            System.out.println("The updated array is: " + newScores[i]);
        }
        sc.close();
        
    }
}
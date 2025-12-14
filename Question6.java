
/**
 * Write a description of class Question6 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Question6
{
    public static void main(String[] args){
      int[][] marks = { {80, 75}, {90, 85} };
    System.out.println("        Nepali   English");
    System.out.println("Student1   " + marks[0][0] + "        " + marks[0][1]);
    System.out.println("Student2   " + marks[1][0] + "        " + marks[1][1]);
    
    for (int i = 0; i < marks.length; i++) {
            int total = 0;
            for (int j = 0; j < marks[i].length; j++) {
                total = total + marks[i][j];
            }  
            System.out.println("Total marks of Student " + (i + 1) + ": " + total);
    }
}
    
}

/**
 * Write a description of class Question7 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Question7
{
    public static void main(String[] args){
        String[][] seats = {
            {"Aarav", "Sita", "Ramesh"},
            {null, null, null}
        };
        
        System.out.println("Seating Chart:");
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {

                // if the seats are empty
                if (seats[i][j] == null || seats[i][j].equals("")) {
                    System.out.print("[empty]  ");
                } else {
                    System.out.print("[" + seats[i][j] + "]  ");
                }
            }
            System.out.println(); 
        }
    }
}
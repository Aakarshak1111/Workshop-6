
public class BookCorner
{
    public static void main(String[] args){
        
        //Categories
        String[] categories = {"Fiction", "Nepali"};
        
        //Titles and Prices (2D arrays)
        String[][] titles = new String[2][1];
        double[][] prices = new double[2][1];
        
        //put one titles and prices for each category
        titles[0][0] = "Asahamati - 5";
        prices[0][0] = 750.0;
        
        titles[1][0] = "Seto Dharti";
        prices[1][0] = 650.0;
        
        //Print category, title and price
        for(int i = 0; i < categories.length; i++){
            
            System.out.println("Category: " + categories[i]);
            
            for(int j = 0; j < titles[i].length; j++){
                
                if (titles[i][j] != null){
                    
                    System.out.println(" Title: " + titles[i][j]);
                    System.out.printf(" Price: %.2f\n" , prices[i][j]);
                    
                }
            }
            
            System.out.println();
        }
        
    }
}
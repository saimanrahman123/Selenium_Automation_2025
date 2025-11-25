package Day3;

public class T2_While_Loop {
    public static void main(String[] args) {

        //create a liner array of countries
        String[] countries = new String[]{"USA", "Canada", "Mexico", "Bangladesh", "China", "India" };

        //loop through entire linear array and print out each of the value using while
        int i = 0;
        while (i < countries.length) {
            System.out.println("Country is " + countries[1]);

            i++; //which is same as i = 1+1;
        }//end of loop
    }//end of main
}//end of class
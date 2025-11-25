package Day5;

public class T4_Loop_Array_Conditions {
    public static void main(String[] args) {
        //create a linear array of fruits
        String[] fruits = new String[]{"Apple", "Banana", "Orange", "Grape"};
        //loop through entire linear array but print only when fruit is grape and apple
        for (int i = 0; i < fruits.length; i++) {
            if (fruits[i] == "Grape"){
                System.out.println("Fruit is " + fruits[i]);
            }
            else if (fruits[i] == "Apple"){
                System.out.println("Fruit is " + fruits[i]);
            }
        }//end of loop



    }//end of main
}//end of class

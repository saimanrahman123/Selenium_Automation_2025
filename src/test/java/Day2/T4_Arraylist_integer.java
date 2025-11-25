package Day2;

import java.util.ArrayList;

public class T4_Arraylist_integer {

    public static void main(String[] args) {

        //declare integer area Arraylist
        ArrayList<Integer> areaCode = new ArrayList<>();
        areaCode.add(212);
        areaCode.add(718);
        areaCode.add(917);
        areaCode.add(505);

        //print out the first and last area code from the Integer array list
        System.out.println("First value is " + areaCode.get(0) + " and the last value is " + areaCode.get(3));

    } //end of main

} //end of class

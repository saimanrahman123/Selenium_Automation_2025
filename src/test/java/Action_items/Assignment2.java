package Action_items;


import java.util.ArrayList;

public class Assignment2 {
    public static void main(String[] args) {
        // Create ArrayLists
        ArrayList<String> region = new ArrayList<>();
        ArrayList<Integer> areaCode = new ArrayList<>();

        // Add 3 values to region list
        region.add("Buffalo");
        region.add("Rochester");
        region.add("Albany");

        // Add 3 values to areaCode list
        areaCode.add(716);  // Buffalo
        areaCode.add(585);  // Rochester
        areaCode.add(518);  // Albany

        // Print only the first and last value from region list
        System.out.println("First region: " + region.get(0));
        System.out.println("Last region: " + region.get(region.size() - 1));

        // Print only the second and third value from areaCode list
        System.out.println("Second area code: " + areaCode.get(1));
        System.out.println("Third area code: " + areaCode.get(2));
    }
}


package codesignal.loops;

import java.util.ArrayList;

class LoopTest {
    public static void main(String[] args) {
        // ArrayList of fruits to include in a fruit salad
        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("apple");
        fruits.add("banana");
        fruits.add("orange");
        fruits.add("kiwi");
        fruits.add("melon");

        // Using a for loop to iterate over the ArrayList of fruits
        // TODO: change to a while loop
//        for (String fruit : fruits) {
//            System.out.println("Adding " + fruit + " to the salad.");
//        }

        while (!fruits.isEmpty()) {
            String fruit = fruits.remove(0);
            System.out.println("Adding " + fruit + " to the salad.");
        }


    }
}

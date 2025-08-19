package codesignal.loops;

import java.util.ArrayList;

class ForloopTest {
    public static void main(String[] args) {
        // ArrayList of fruits to be used in fruit salad
        ArrayList<String> fruits= new ArrayList<>();
        fruits.add("apple");
        fruits.add("banana");
        fruits.add("kiwi");
        fruits.add("mango");

        // TODO: Loop over the ArrayList of fruits and add them to the fruit salad with a print statement
        for (String fruit : fruits) {
            // Print a statement for adding each fruit to the fruit salad
            System.out.println("Adding " + fruit + " to the fruit salad.");
            // TODO: Print a statement for adding each fruit to the fruit salad.
        }
    }
}

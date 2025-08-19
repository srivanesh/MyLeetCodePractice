package codesignal.loops;

import java.util.ArrayList;

class WhileLoop {
    public static void main(String[] args) {
        // This code will create a simplified fruit salad with the provided fruits
        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("apple");
        fruits.add("banana");
        fruits.add("cherry");
        fruits.add("date");

        StringBuilder fruitsInSalad = new StringBuilder();

        int index = 0;
        // TODO: Create a while loop that assembles a string of fruit names separated by spaces, without adding a space after the last fruit
        // Hint: Consider using a conditional to determine when to add a space
        while (index < fruits.size()) {
            // Append the current fruit to the StringBuilder
            fruitsInSalad.append(fruits.get(index));
            // Check if it's not the last fruit to add a space
            if (index < fruits.size() - 1) {
                fruitsInSalad.append(" ");
            }
            index++;  // Move to the next fruit
        }

        System.out.println(fruitsInSalad);  // Output the fruits in the salad
    }
}

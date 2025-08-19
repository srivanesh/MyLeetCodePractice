package codesignal.loops;


import java.util.Arrays;

class WhileLoop2 {
    public static void main(String[] args) {
        // Define a string named 'word' to represent the phrase we'll work with
        String word = "FRUIT Salad";

        // TODO: Initialize a counter to hold the number of non-vowel characters
        int non_vowel = 0;

        // TODO: Use a for-each loop to iterate over each character in the string
        for(int i=0; i< word.length(); i++){
            char c = word.charAt(i);
            if(Arrays.asList("a","e","i","o","u").contains(String.valueOf(c).toLowerCase()) || c == ' ') {
                // If the character is a vowel or a space, skip it
                continue;
            } else {
                // If the character is not a vowel or a space, increase the counter
                non_vowel++;
            }

        }

        System.out.println("Number of non-vowel characters: " + non_vowel);

        // TODO: Inside the loop, write a condition to check if the character is not a vowel or a space
        // Don't forget to consider both lowercase and uppercase characters

        // TODO: If the condition is true, increase the counter for non-vowel characters

        // TODO: Finally, print out the count of non-vowel characters
    }
}

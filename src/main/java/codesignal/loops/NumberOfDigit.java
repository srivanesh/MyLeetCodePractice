package codesignal.loops;


public class NumberOfDigit {
    // TODO: Define a function to count digits in the given text
    // The function should take one parameter: a string reference to the text
    static int countDigits(String text) {
        int count = 0;
        for (char c : text.toCharArray()) {
            if (Character.isDigit(c)) {
                count++;
            }
        }
        return count;
    }

    // TODO: Implement a loop that goes through each character in the string
    public static void main(String[] args) {
        String sampleText = "There are 2 apples and 3 bananas.";
        int digitCount = countDigits(sampleText);
        System.out.println("Number of digits in the text: " + digitCount); // Should print out 2

        // TODO: If the character is a digit, increment the count

        // TODO: After defining the function, call it in the main function with a sample string
    }
}

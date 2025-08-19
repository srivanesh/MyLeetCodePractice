package codesignal.loops;


class ASCII {
    static String encryptString(String text) {
        StringBuilder encrypted = new StringBuilder();
        for (char c : text.toCharArray()) {
            // TODO: Check if `c` is a letter and it is not the letter 'z' or 'Z'.
            if ((c >= 'a' && c < 'z') || (c >= 'A' && c < 'Z')) {
                encrypted.append((char) (c + 1));
            } else if (c == 'z') {
                encrypted.append('a');
            } else if (c == 'Z') {
                encrypted.append('A');
            } else {
                encrypted.append(c);
            }
            // If it is a letter other than 'z' or 'Z', shift its value by 1 in the ASCII table.
            // If the letter is 'z', change it to 'a'. If it is 'Z', change it to 'A'.
            // If `c` is not a letter, append it unchanged to the encrypted string.
        }
        return encrypted.toString();
    }

    public static void main(String[] args) {
        String encryptedText = encryptString("Hello, Java!");
        System.out.println("The encrypted text is: " + encryptedText); // Should print out "Ifmmp, Kbwb!"
    }
}
